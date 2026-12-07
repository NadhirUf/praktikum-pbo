/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul_9;

/**
 *
 * @author mbp
 */
public class MethodMain {
    public static void main(String[] args) {
        Persegi psg = new Persegi();
        System.out.println("Persegi");
        System.out.println("Keliling =" + psg.getKell());
        System.out.println("Luas = "+psg.getLuas());
        
        System.out.println("========================================");
        
        System.out.println("Persegi Panjang");
        persegiPanjang pp = new persegiPanjang();
        System.out.println("Keliling Persegi Panjang = " + pp.getKell());
        System.out.println("Luas Persegi Panjang = " + pp.getLuas());
        
        System.out.println("========================================");
        
        System.out.println("Jajar Genjang");
        jajarGenjang jg = new jajarGenjang();
        System.out.println("Keliling Jajar Genjang = " + jg.getKell());
        System.out.println("Luas Jajar Genjang = " + jg.getLuas());
        
        System.out.println("========================================");
        
        System.out.println("Segitiga");
        
        Segitiga sg = new Segitiga();
        System.out.println("Keliling Segitiga = " + sg.getKell());
        System.out.println("Luas Segitiga = " + sg.getLuas());
        
        System.out.println("========================================");
        
        System.out.println("Lingkaran");
        
        Lingkaran lk = new Lingkaran();
        System.out.println("Keliling Lingkaran = " + lk.getKell());
        System.out.println("Luas Lingkaran = " + lk.getLuas());
    }
}
