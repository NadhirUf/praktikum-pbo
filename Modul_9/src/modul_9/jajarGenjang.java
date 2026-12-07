/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul_9;

/**
 *
 * @author mbp
 */
public class jajarGenjang extends methodAbstract{
    double alas = 9;
    double tinggi = 5;
    double sisiMiring = 6;
    
    @Override
    public double luas(){
        return alas * tinggi;
    }
    
    @Override
    public double keliling(){
        return 2 * (alas + sisiMiring);
    }
}
