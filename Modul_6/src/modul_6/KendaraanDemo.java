package modul_6;

public class KendaraanDemo {
    public static void main(String[] args) {
        Mobil mobil = new Mobil();
        Pesawat pesawat = new Pesawat();

        System.out.println("=== Data Mobil ===");
        System.out.println("Merk          : " + mobil.merk);
        System.out.println("Jumlah Roda   : " + mobil.jumlahRoda);
        System.out.println("Kecepatan Maks: " + mobil.kecepatanMaks);
        System.out.println("Jumlah Pintu  : " + mobil.jumlahPintu);

        System.out.println("\n=== Data Pesawat ===");
        System.out.println("Merk            : " + pesawat.merk);
        System.out.println("Jumlah Roda     : " + pesawat.jumlahRoda);
        System.out.println("Kecepatan Maks  : " + pesawat.kecepatanMaks);
        System.out.println("Jumlah Penumpang: " + pesawat.jumlahPenumpang);
    }
}