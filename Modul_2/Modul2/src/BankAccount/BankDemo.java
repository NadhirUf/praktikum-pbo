/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BankAccount;

/**
 *
 * @author Nadhir
 */
public class BankDemo {
  public static void main(String[] args) {
      Bank rekening1 = new Bank();
      rekening1.nama = "Nadhir";
      rekening1.no_rekening = 1234567890;
      rekening1.saldo = 500000;
      
      rekening1.saldo_sekarang();
      System.out.println("---------------------------------------");
      
      rekening1.menabung(100000);
      rekening1.transfer(200000);
      System.out.println("---------------------------------------");

      rekening1.cek_saldo();
       System.out.println("---------------------------------------");

  }  
}
