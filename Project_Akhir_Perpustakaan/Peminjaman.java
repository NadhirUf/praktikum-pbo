/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mbp
 */
import java.time.LocalDate;

/**
 * Class Peminjaman -> mencatat satu transaksi pinjam.
 * Contoh hubungan antar object: satu Peminjaman memegang
 * satu object Anggota dan satu object Buku.
 */
public class Peminjaman {

    private final Anggota anggota;
    private final Buku buku;
    private final LocalDate tglPinjam;
    private LocalDate tglKembali; // null selama belum dikembalikan
    private int denda;
    private boolean dikembalikan;

    public Peminjaman(Anggota anggota, Buku buku, LocalDate tglPinjam) {
        this.anggota = anggota;
        this.buku = buku;
        this.tglPinjam = tglPinjam;
        this.dikembalikan = false;
    }

    public Anggota getAnggota() {
        return anggota;
    }

    public Buku getBuku() {
        return buku;
    }

    public LocalDate getTglPinjam() {
        return tglPinjam;
    }

    public LocalDate getTglKembali() {
        return tglKembali;
    }

    public int getDenda() {
        return denda;
    }

    public boolean isDikembalikan() {
        return dikembalikan;
    }

    /** Menandai transaksi selesai. */
    public void selesai(LocalDate tglKembali, int denda) {
        this.tglKembali = tglKembali;
        this.denda = denda;
        this.dikembalikan = true;
    }
}
