public class Pegawai {
    String nama;
    int nip;
    double gaji;
 
    public void setData(String nama, int nip, double gaji) {
        this.nama = nama;
        this.nip = nip;
        this.gaji = gaji;
    }
 
    public void tampilkanData() {
        System.out.println("Nama : " + nama);
        System.out.println("NIP  : " + nip);
        System.out.println("Gaji : Rp " + gaji);
        System.out.println("---------------------------");
    }
}