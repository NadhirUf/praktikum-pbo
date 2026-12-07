/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul_11;

/**
 *
 * @author mbp
 */
public class Myclass {
    public static void main(String[] args) {
        
        //membuat object outer class
        OuterDemo outer = new OuterDemo();
        
        //mengakses method outer class
        outer.displayInner();
    }
}
