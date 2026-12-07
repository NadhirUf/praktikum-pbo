/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul_5;

/**
 *
 * @author mbp
 */
public class BukuDemo {
    public static void main(String[] args) {
        Buku b1 = new Buku();
        Buku b2 = new Buku("Pramoedya Ananta Toer", "Bumi Manusia");
        Buku b3 = new Buku("Andrea Hirata", "Laskar Pelangi", 2005, 3, 75000);
        Buku b4 = new Buku("Tere Liye", "Hujan", 2016, 2, 68000);
        Buku b5 = new Buku("Dee Lestari", "Supernova", 2001, 1, 80000);
        Buku b6 = new Buku("Eka Kurniawan", "Cantik itu luka", 2002, 4, 72000);
        Buku b7 = new Buku("J.K. Rowling", "Harry Potter");
        Buku b8 = new Buku();
        Buku b9 = new Buku("Ahmad Fuadi", "Negeri 5 Menara", 2009, 5, 65000);
        Buku b10 = new Buku("Habiburrahman El Shirazy", "Ayat-Ayat Cinta", 2004, 10, 60000);
        
        b1.tampilkan();
        b2.tampilkan();
        b3.tampilkan();
        b4.tampilkan();
        b5.tampilkan();
        b6.tampilkan();
        b7.tampilkan();
        b8.tampilkan();
        b9.tampilkan();
        b10.tampilkan();
        
    }
    
}
