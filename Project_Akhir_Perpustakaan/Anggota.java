/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mbp
 */
/**
 * ABSTRACT CLASS Anggota
 * - Tidak bisa dibuat objeknya langsung (new Anggota(...) akan error).
 * - Menjadi "induk" untuk Mahasiswa dan Dosen (INHERITANCE).
 * - Atribut dibuat private dan diakses lewat getter/setter (ENCAPSULATION).
 * - Method abstract wajib ditulis ulang oleh anak class (POLYMORPHISM).
 */
public abstract class Anggota {

    // ENCAPSULATION: atribut private, tidak bisa diubah sembarangan dari luar class
    private String id;
    private String nama;
    private int jumlahPinjam; // jumlah buku yang sedang dipinjam

    public Anggota(String id, String nama) {
        setId(id);
        setNama(nama);
        this.jumlahPinjam = 0;
    }

    // ---------- Getter & Setter (dengan validasi) ----------
    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID anggota tidak boleh kosong");
        }
        this.id = id.trim();
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama anggota tidak boleh kosong");
        }
        this.nama = nama.trim();
    }

    public int getJumlahPinjam() {
        return jumlahPinjam;
    }

    // ---------- Method biasa (diwariskan apa adanya ke anak class) ----------
    public void tambahPinjam() {
        jumlahPinjam++;
    }

    public void kurangiPinjam() {
        if (jumlahPinjam > 0) {
            jumlahPinjam--;
        }
    }

    public boolean bisaPinjam() {
        return jumlahPinjam < getBatasBuku();
    }

    // ---------- Method abstract (HARUS di-override anak class) ----------
    public abstract String getTipe();

    public abstract int getBatasBuku();   // maksimal buku yang boleh dipinjam

    public abstract int getBatasHari();   // lama pinjam maksimal (hari)

    public abstract int getDendaPerHari();

    /** POLYMORPHISM: cara hitung denda berbeda di tiap jenis anggota. */
    public abstract int hitungDenda(int hariTerlambat);

    @Override
    public String toString() {
        return id + " - " + nama + " (" + getTipe() + ")";
    }
}