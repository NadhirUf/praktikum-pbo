public class RekeningBank {
    double saldo;
    String no_rekening;
    String nama;
 
    // NON-VOID: mengembalikan nilai saldo agar bisa dipakai di tempat lain
    public double cek_saldo() {
        return saldo;
    }
 
    // VOID + PARAMETER: mengubah data (menambah saldo)
    public void menabung(double jumlah) {
        saldo = saldo + jumlah;
    }
 
    public void menarik(double jumlah) {
        if (jumlah > saldo) {
            System.out.println("Saldo tidak cukup untuk melakukan penarikan");
        } else {
            saldo = saldo - jumlah;
        }
    }
 
    // parameter kedua method ini adalah OBJECT RekeningBank lain
    public void transfer(RekeningBank tujuan, double jumlah) {
        if (jumlah > saldo) {
            System.out.println("Saldo tidak cukup untuk transfer");
        } else {
            saldo = saldo - jumlah;
            tujuan.saldo = tujuan.saldo + jumlah;
        }
    }
}