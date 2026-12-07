/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nadhir
 */
public class RotiDemo {
    public static void main(String[] args) {
        Roti roti1 = new Roti();
        roti1.beriWarna("HIjau");
        roti1.beriRasa("Pandan");
        roti1.timbangBerat(30);
        roti1.hargaJual(6000);
        roti1.infoRoti();
        
        System.out.println("------------------------");
        
        Roti roti2 = new Roti();
        roti2.beriWarna("Coklat");
        roti2.beriRasa("Coklat");
        roti2.timbangBerat(25);
        roti2.hargaJual (5000);
        roti2.infoRoti();
        
        System.out.println("------------------------");
        
        Roti roti3 = new Roti();
        roti3.beriWarna("Putih");
        roti3.beriRasa("Vanilla");
        roti3.timbangBerat(20);
        roti3.hargaJual (4000);
        roti3.infoRoti();
        
        System.out.println("------------------------");
        
    }
}
