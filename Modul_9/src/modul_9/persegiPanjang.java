/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul_9;

/**
 *
 * @author mbp
 */
public class persegiPanjang extends methodAbstract {
    int panjang = 6;
    int lebar = 4;
    
    @Override
    public double luas(){
        return panjang*lebar;
    }
    
    @Override
    public double keliling(){
        return 2 * (panjang + lebar);
    }
}
