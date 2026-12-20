/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mbp
 */
/**
 * INTERFACE DapatDipinjam
 * Berisi "kontrak" aksi peminjaman. Class yang meng-implement interface ini
 * (yaitu Perpustakaan) WAJIB menulis isi kedua method di bawah.
 */
public interface DapatDipinjam {

    /** Memproses peminjaman buku oleh anggota. */
    Peminjaman pinjam(Anggota anggota, Buku buku);

    /**
     * Memproses pengembalian buku.
     * @param lamaHari buku sudah dipinjam berapa hari
     * @return besar denda (0 jika tepat waktu)
     */
    int kembalikan(Peminjaman peminjaman, int lamaHari);
}