/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul_6;

/**
 *
 * @author mbp
 */
public class Teknisi extends Pegawai {
    public static void main(String[] args) {
        double lemburPerjam = 40000;
        double gajiPerBulan;
        Pegawai pegawai = new Pegawai();
        gajiPerBulan = pegawai.gajiPokok + lemburPerjam;
        System.out.println(gajiPerBulan);
    }
}
