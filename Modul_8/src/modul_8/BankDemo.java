package modul_8;

public class BankDemo {
    public static void main(String[] args) {
        Bank bankPribadi = new BankPribadi();
        Bank bankUmum = new BankUmum();
        Bank bankPasar = new BankPasar();
        Bank bankSyariah = new BankSyariah();

        System.out.println("Rasio Bunga Bank Pribadi : " + bankPribadi.rasioBunga() + "%");
        System.out.println("Rasio Bunga Bank Umum    : " + bankUmum.rasioBunga() + "%");
        System.out.println("Rasio Bunga Bank Pasar   : " + bankPasar.rasioBunga() + "%");
        System.out.println("Rasio Bunga Bank Syariah : " + bankSyariah.rasioBunga() + "%");
    }
}