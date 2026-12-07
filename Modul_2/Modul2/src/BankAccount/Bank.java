/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BankAccount;

/**
 *
 * @author Nadhir
 */
public class Bank {
  int saldo;
  int no_rekening;
  String nama;
  
  void saldo_sekarang() {
      System.out.println("Saldo anda sekarang: " + saldo);
  }
  void cek_saldo() {
      System.out.println("Saldo anda tersisa: " + saldo);
  }
  
  void menabung(int jumlah) {
      saldo = saldo + jumlah;
      System.out.println("Anda memasukkan uang senilai: " + jumlah);
  }
  
  void menarik(int jumlah) {
      saldo = saldo - jumlah;
      System.out.println("Uang yang anda tarik adalah senilai: " + jumlah);
  }
  
  void transfer(int jumlah) {
      saldo = saldo - jumlah;
      System.out.println("Anda mentransfer uang senilai: " + jumlah);
  }
}
