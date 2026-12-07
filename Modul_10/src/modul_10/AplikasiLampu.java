package modul_10;

import java.util.Scanner;

public class AplikasiLampu {
    public static void main(String[] args) {
        Lampu lampu = new Lampu();
        Scanner sc = new Scanner(System.in);
        lampu.setSaklar(Lampu.LAMPU_MATI);   // kondisi awal
        int pilihan;

        do {
            System.out.println("\nStatus Lampu = " + lampu.statusLampu);
            System.out.println("0=Mati  1=Nyala  2=Redup  9=Keluar");
            pilihan = sc.nextInt();

            if (pilihan == 0) {
                lampu.matikanLampu();
            } else if (pilihan == 1) {
                lampu.hidupkanLampu();
            } else if (pilihan == 2) {
                lampu.redupkanLampu();
            } else if (pilihan != 9) {
                System.out.println("Pilihan tidak valid");
            }
        } while (pilihan != 9);
    }
}
