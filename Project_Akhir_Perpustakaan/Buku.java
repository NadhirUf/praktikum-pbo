/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mbp
 */
/**
 * Class Buku -> contoh CLASS & OBJECT.
 * Atribut stok dibuat private (ENCAPSULATION): stok hanya berubah lewat
 * method kurangiStok() / tambahStok() yang sudah ada aturannya.
 */
public class Buku {

    private String kode;
    private String judul;
    private String penulis;
    private int stok;

    public Buku(String kode, String judul, String penulis, int stok) {
        setKode(kode);
        setJudul(judul);
        setPenulis(penulis);
        setStok(stok);
    }

    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        this.kode = wajibIsi(kode, "Kode buku");
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = wajibIsi(judul, "Judul buku");
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = wajibIsi(penulis, "Penulis");
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        if (stok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif");
        }
        this.stok = stok;
    }

    public void kurangiStok() {
        if (stok == 0) {
            throw new IllegalStateException("Stok buku \"" + judul + "\" habis");
        }
        stok--;
    }

    public void tambahStok() {
        stok++;
    }

    private static String wajibIsi(String teks, String label) {
        if (teks == null || teks.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " tidak boleh kosong");
        }
        return teks.trim();
    }

    @Override
    public String toString() {
        return kode + " - " + judul + " (stok: " + stok + ")";
    }
}
