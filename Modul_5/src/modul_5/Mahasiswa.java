/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modul_5;

/**
 *
 * @author mbp
 */
public class Mahasiswa {
    String nama;
    int nim;
    String alamat;
    
    public Mahasiswa () {
        nama = "Tanpa Nama";
        nim = 0;
        alamat = "Tidak tersedia";
        System.out.println("Object Mahasiswa dibuat dengan default constructor");
    }
    
    public void tampilkan() {
        System.out.println("Nama : " + nama);
        System.out.println("Nim :" + nim);
        System.out.println("Alamat :" + alamat);
    }
    
}
