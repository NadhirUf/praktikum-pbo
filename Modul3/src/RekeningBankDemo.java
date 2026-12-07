public class RekeningBankDemo {
    public static void main(String[] args) {
        RekeningBank budi = new RekeningBank();
        budi.nama = "Budi";
        budi.no_rekening = "1234567890";
        budi.saldo = 500000;
 
        RekeningBank sari = new RekeningBank();
        sari.nama = "Sari";
        sari.no_rekening = "0987654321";
        sari.saldo = 200000;
 
        System.out.println("Saldo awal " + budi.nama + " : Rp " + budi.cek_saldo());
 
        budi.menabung(100000);
        System.out.println("Setelah menabung 100000 : Rp " + budi.cek_saldo());
 
        budi.menarik(50000);
        System.out.println("Setelah menarik 50000   : Rp " + budi.cek_saldo());
 
        budi.transfer(sari, 200000);
        System.out.println("Setelah transfer 200000 ke " + sari.nama + " : Rp " + budi.cek_saldo());
 
        System.out.println("Saldo " + sari.nama + " sekarang : Rp " + sari.cek_saldo());
    }
}