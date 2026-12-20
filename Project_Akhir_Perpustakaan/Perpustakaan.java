/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mbp
 */
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Class Perpustakaan -> "otak" aplikasi (pengelola data dan aturan).
 * - implements DapatDipinjam  -> penerapan INTERFACE.
 * - Semua list bersifat private (ENCAPSULATION); dari luar hanya bisa dibaca
 *   lewat getter yang mengembalikan list read-only.
 * - Memanggil anggota.hitungDenda() lewat tipe Anggota -> POLYMORPHISM.
 */
public class Perpustakaan implements DapatDipinjam {

    private final List<Buku> daftarBuku = new ArrayList<>();
    private final List<Anggota> daftarAnggota = new ArrayList<>();
    private final List<Peminjaman> daftarPeminjaman = new ArrayList<>();

    // ---------- Buku ----------
    public void tambahBuku(Buku buku) {
        for (Buku b : daftarBuku) {
            if (b.getKode().equalsIgnoreCase(buku.getKode())) {
                throw new IllegalStateException("Kode buku " + buku.getKode() + " sudah dipakai");
            }
        }
        daftarBuku.add(buku);
    }

    public void hapusBuku(Buku buku) {
        for (Peminjaman p : daftarPeminjaman) {
            if (!p.isDikembalikan() && p.getBuku() == buku) {
                throw new IllegalStateException("Buku masih dipinjam, tidak bisa dihapus");
            }
        }
        daftarBuku.remove(buku);
    }

    // ---------- Anggota ----------
    public void tambahAnggota(Anggota anggota) {
        for (Anggota a : daftarAnggota) {
            if (a.getId().equalsIgnoreCase(anggota.getId())) {
                throw new IllegalStateException("ID anggota " + anggota.getId() + " sudah dipakai");
            }
        }
        daftarAnggota.add(anggota);
    }

    public void hapusAnggota(Anggota anggota) {
        if (anggota.getJumlahPinjam() > 0) {
            throw new IllegalStateException("Anggota masih meminjam buku, tidak bisa dihapus");
        }
        daftarAnggota.remove(anggota);
    }

    // ---------- Implementasi interface DapatDipinjam ----------
    @Override
    public Peminjaman pinjam(Anggota anggota, Buku buku) {
        if (anggota == null || buku == null) {
            throw new IllegalArgumentException("Pilih anggota dan buku terlebih dahulu");
        }
        if (!anggota.bisaPinjam()) {
            throw new IllegalStateException(anggota.getNama() + " sudah mencapai batas pinjam ("
                    + anggota.getBatasBuku() + " buku)");
        }
        for (Peminjaman p : daftarPeminjaman) {
            if (!p.isDikembalikan() && p.getAnggota() == anggota && p.getBuku() == buku) {
                throw new IllegalStateException("Anggota ini masih meminjam buku yang sama");
            }
        }
        buku.kurangiStok();     // akan error sendiri jika stok habis
        anggota.tambahPinjam();
        Peminjaman p = new Peminjaman(anggota, buku, LocalDate.now());
        daftarPeminjaman.add(p);
        return p;
    }

    @Override
    public int kembalikan(Peminjaman peminjaman, int lamaHari) {
        if (peminjaman.isDikembalikan()) {
            throw new IllegalStateException("Buku ini sudah dikembalikan");
        }
        Anggota anggota = peminjaman.getAnggota(); // bertipe Anggota (bisa Mahasiswa / Dosen)
        int hariTerlambat = Math.max(0, lamaHari - anggota.getBatasHari());
        int denda = anggota.hitungDenda(hariTerlambat); // POLYMORPHISM: hasil tergantung jenis objek

        peminjaman.selesai(peminjaman.getTglPinjam().plusDays(lamaHari), denda);
        peminjaman.getBuku().tambahStok();
        anggota.kurangiPinjam();
        return denda;
    }

    // ---------- Getter (read-only) ----------
    public List<Buku> getDaftarBuku() {
        return Collections.unmodifiableList(daftarBuku);
    }

    public List<Anggota> getDaftarAnggota() {
        return Collections.unmodifiableList(daftarAnggota);
    }

    public List<Peminjaman> getDaftarPeminjaman() {
        return Collections.unmodifiableList(daftarPeminjaman);
    }

    /** Data contoh supaya aplikasi langsung terisi saat demo. */
    public void isiDataContoh() {
        tambahBuku(new Buku("B001", "Pemrograman Java Dasar", "Budi Raharjo", 3));
        tambahBuku(new Buku("B002", "Algoritma dan Struktur Data", "Rinaldi Munir", 2));
        tambahBuku(new Buku("B003", "Basis Data", "Abdul Kadir", 1));
        tambahAnggota(new Mahasiswa("M001", "Nadhir"));
        tambahAnggota(new Dosen("D001", "Pak Yudi"));
    }

    /** Format angka menjadi rupiah, contoh 15000 -> "Rp15.000". */
    public static String rupiah(int nilai) {
        return "Rp" + String.format("%,d", nilai).replace(',', '.');
    }
}
