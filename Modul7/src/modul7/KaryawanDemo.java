/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul7;
/**
 *
 * @author mbp
 */
public class KaryawanDemo {
    public static void main(String[] args) {  
        
        // Karyawan
        Karyawan k1 = new Karyawan();
        k1.setNama("Luffy");
        k1.setGaji(2500000);
        k1.setUsia(22);
        
        // Manager 1
        Manager m1 = new Manager();
        m1.setNama("Luffy");       // Ngisi brankas Bapaknya (Karyawan)
        m1.setGaji(2500000f);       // Ngisi brankas Bapaknya
        m1.setUsia(21);            // Ngisi brankas Bapaknya
        m1.setJamKerja(8.5f);      // Ngisi brankas VIP miliknya sendiri! (Pakai 'f' karena tipe datanya float)

        // Manager 2
        Manager m2 = new Manager();
        m2.setNama("Zoro");
        m2.setGaji(3000000f);
        m2.setUsia(23);
        m2.setJamKerja(8.5f);      // Modifikasi jam kerja

        // Manager 3
        Manager m3 = new Manager();
        m3.setNama("Nami");
        m3.setGaji(4000000f);
        m3.setUsia(20);
        m3.setJamKerja(8.5f);

        // Manager 4
        Manager m4 = new Manager();
        m4.setNama("Sanji");
        m4.setGaji(2800000f);
        m4.setUsia(22);
        m4.setJamKerja(8.5f);

        // Manager 5
        Manager m5 = new Manager();
        m5.setNama("Usopp");
        m5.setGaji(1500000f);
        m5.setUsia(20);
        m5.setJamKerja(8.5f);
        
        System.out.println(k1.getNama());
        System.out.println(k1.getGaji());
        System.out.println(k1.getUsia());
        
        System.out.println("=== DATA MANAGER 1 ===");
        // Mengambil private variable dari class Bapak (Karyawan)
        System.out.println("Nama: " + m1.getNama());
        System.out.println("Usia: " + m1.getUsia());
        System.out.println("Gaji Dasar: " + m1.getGaji());
        // Mengambil private variable dari class Anak (Manager)
        System.out.println("Jam Kerja Baru: " + m1.jamKerja() + " Jam");
        System.out.println("Gaji Khusus VIP: " + m1.getGajiManager());

        System.out.println("\n=== DATA MANAGER 2 ===");
        System.out.println("Nama: " + m2.getNama());
        System.out.println("Usia: " + m2.getUsia());
        System.out.println("Gaji Dasar: " + m2.getGaji());
        System.out.println("Jam Kerja Baru: " + m2.jamKerja() + " Jam");
        System.out.println("Gaji Khusus VIP: " + m2.getGajiManager());     
        
        System.out.println("\n=== DATA MANAGER 3 ===");
        System.out.println("Nama: " + m3.getNama());
        System.out.println("Usia: " + m3.getUsia());
        System.out.println("Gaji Dasar: " + m3.getGaji());
        System.out.println("Jam Kerja Baru: " + m3.jamKerja() + " Jam");
        System.out.println("Gaji Khusus VIP: " + m3.getGajiManager());  
        
        System.out.println("\n=== DATA MANAGER 4 ===");
        System.out.println("Nama: " + m4.getNama());
        System.out.println("Usia: " + m4.getUsia());
        System.out.println("Gaji Dasar: " + m4.getGaji());
        System.out.println("Jam Kerja Baru: " + m4.jamKerja() + " Jam");
        System.out.println("Gaji Khusus VIP: " + m4.getGajiManager());  
        
        System.out.println("\n=== DATA MANAGER 5 ===");
        System.out.println("Nama: " + m5.getNama());
        System.out.println("Usia: " + m5.getUsia());
        System.out.println("Gaji Dasar: " + m5.getGaji());
        System.out.println("Jam Kerja Baru: " + m5.jamKerja() + " Jam");
        System.out.println("Gaji Khusus VIP: " + m5.getGajiManager());  
    }
}
