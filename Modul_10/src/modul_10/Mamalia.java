/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul_10;

/**
 *
 * @author mbp
 */
public class Mamalia implements ActivityAnimal {
    public void eat() {
        System.out.println("Mamalia eats");
    }
    
    public void travel() {
        System.out.println("Mamalia travels");
    }
    
    public int noOfLegs() {
        return 0;
    }
    
    public static void main(String[] args) {
        Mamalia m = new Mamalia();
        m.eat();
        m.travel();
    }
    
}
