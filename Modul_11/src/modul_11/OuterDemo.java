/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul_11;

/**
 *
 * @author mbp
 */
public class OuterDemo {
    int num;
    
    // Inner class
    private class InnerDemo{
        private void print() {
            System.out.println("Ini merupakan method inner class");
        }
    }
    
    // Akses method inner class dari method outer class
    void displayInner() {
        InnerDemo inner = new InnerDemo();
        inner.print();
    }
}
