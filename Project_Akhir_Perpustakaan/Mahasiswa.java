/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mbp
 */
/**
 * Class Mahasiswa -> INHERITANCE: "extends Anggota".
 * Aturan: pinjam maksimal 3 buku, 7 hari, denda Rp1.000 per hari.
 */
public class Mahasiswa extends Anggota {

    private static final int BATAS_BUKU = 3;
    private static final int BATAS_HARI = 7;
    private static final int DENDA_PER_HARI = 1000;

    public Mahasiswa(String id, String nama) {
        super(id, nama); // memanggil constructor class induk
    }

    @Override
    public String getTipe() {
        return "Mahasiswa";
    }

    @Override
    public int getBatasBuku() {
        return BATAS_BUKU;
    }

    @Override
    public int getBatasHari() {
        return BATAS_HARI;
    }

    @Override
    public int getDendaPerHari() {
        return DENDA_PER_HARI;
    }

    @Override
    public int hitungDenda(int hariTerlambat) {
        return hariTerlambat * DENDA_PER_HARI;
    }
}