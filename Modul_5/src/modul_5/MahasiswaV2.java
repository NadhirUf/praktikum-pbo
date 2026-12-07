/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modul_5;

/**
 *
 * @author mbp
 */
public class MahasiswaV2 {
    String nama;
    String nim;
    int semester;
    
    public MahasiswaV2 (String n,String nm, int smt) {
        nama = n;
        nim = nm;
        semester = smt;
        System.out.println("Object Mahasiswa dibuat dengan parameterized constructor");
    }
    
    public void tampilkan() {
        System.out.println("Nama : " + nama);
        System.out.println("Nim : " + nim);
        System.out.println("Semester: " + semester);
    }
    
}
