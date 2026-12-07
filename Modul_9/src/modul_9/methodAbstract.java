/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul_9;

/**
 *
 * @author mbp
 */
public abstract class methodAbstract {
    public abstract double luas();
    public abstract double keliling();
    
    public double getLuas(){
        return luas();
    }
    
    public double getKell(){
        return keliling();
    }
}
