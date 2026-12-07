package modul_5;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mbp
 */
public class Buku {
    String namaPengarang;
    String judulBuku;
    int tahunTerbit;
    int cetakanKe;
    double hargaJual;
    
    public Buku() {
        namaPengarang = "Tidak diketahui";
        judulBuku = "Tanpa Judul";
        tahunTerbit = 0;
        cetakanKe = 0;
        hargaJual = 0.0;
    }
    
    public Buku(String np, String jb) {
        namaPengarang = np;
        judulBuku = jb;
        tahunTerbit = 0;
        cetakanKe = 1;
        hargaJual = 0.0;
    }
    
    public Buku(String np, String jb, int tt, int ck, double hj) {
        namaPengarang = np;
        judulBuku = jb;
        tahunTerbit = tt;
        cetakanKe = ck;
        hargaJual = hj;
    }
    
    public void tampilkan() {
        System.out.println("Pengarang :" + namaPengarang);
        System.out.println("Judul Buku :" + judulBuku);
        System.out.println("Tahun Terbit :" + tahunTerbit);
        System.out.println("Cetakan Ke :" + cetakanKe);
        System.out.println("Harga Jual :" + hargaJual);
    }
}
