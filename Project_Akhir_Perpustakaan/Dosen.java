/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mbp
 */
/**
 * Class Dosen -> INHERITANCE: "extends Anggota".
 * Aturan: pinjam maksimal 5 buku, 14 hari, denda Rp500 per hari.
 * Method hitungDenda() ditulis ulang (override) sehingga hasilnya
 * berbeda dari Mahasiswa -> contoh POLYMORPHISM.
 */
public class Dosen extends Anggota {

    private static final int BATAS_BUKU = 5;
    private static final int BATAS_HARI = 14;
    private static final int DENDA_PER_HARI = 500;

    public Dosen(String id, String nama) {
        super(id, nama);
    }

    @Override
    public String getTipe() {
        return "Dosen";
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