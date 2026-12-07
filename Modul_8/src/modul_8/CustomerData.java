package modul_8;

public class CustomerData {
    String nama;
    String alamat;
    String tanggalLahir;
    String pekerjaan;
    double gaji;

    // constructor kosong
    public CustomerData() {
    }

    // constructor dengan sebagian data
    public CustomerData(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
    }

    // constructor lengkap (overloading: jumlah parameter berbeda)
    public CustomerData(String nama, String alamat, String tanggalLahir, String pekerjaan, double gaji) {
        this.nama = nama;
        this.alamat = alamat;
        this.tanggalLahir = tanggalLahir;
        this.pekerjaan = pekerjaan;
        this.gaji = gaji;
    }

    public void tampilkanData() {
        System.out.println("Nama: " + nama + ", Alamat: " + alamat +
                ", TTL: " + tanggalLahir + ", Pekerjaan: " + pekerjaan + ", Gaji: " + gaji);
    }
}