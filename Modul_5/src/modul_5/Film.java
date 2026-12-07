/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul_5;

/**
 *
 * @author mbp
 */
public class Film {
    String judul;
    String genre;
    int tahunRilis;
    
    public Film() {
        judul = "Tanpa Judul";
        genre = "Belum Ditentukan";
        tahunRilis = 0;
        System.out.println("Film dibuat dengan default constructor");
    }
    
    public Film(String j, String g, int th) {
        judul = j;
        genre = g;
        tahunRilis = th;
        System.out.println("FIlm dibuat dengan parameterized constructor");
    }
    
    public void tampilkan() {
        System.out.println("Judul :" + judul);
        System.out.println("Genre :" + genre);
        System.out.println("Tahun Rilis :" + tahunRilis);
        System.out.println("-----------------------------");
    }
}
