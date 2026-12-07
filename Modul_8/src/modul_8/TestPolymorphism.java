/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul_8;

/**
 *
 * @author mbp
 */
public class TestPolymorphism {
    public static void main(String[] args){
        KucingV2 tom = new KucingV2();
        tom.beriNama("TOM");
        System.out.println(tom.panggilNama());
        System.out.println(tom.makananFavorit());
        System.out.println(tom.perilaku());
        
        Anjing bull = new Anjing();
        bull.beriNama("BULL");
        System.out.println(bull.panggilNama());
        System.out.println(bull.makananFavorit());
        System.out.println(bull.perilaku());
    }
}
