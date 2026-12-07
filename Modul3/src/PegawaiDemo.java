public class PegawaiDemo {
    public static void main(String[] args) {
        Pegawai p1 = new Pegawai();
        p1.setData("Andi", 101, 5000000);
 
        Pegawai p2 = new Pegawai();
        p2.setData("Budi", 102, 5500000);
 
        Pegawai p3 = new Pegawai();
        p3.setData("Citra", 103, 6000000);
 
        Pegawai p4 = new Pegawai();
        p4.setData("Dewi", 104, 4800000);
 
        Pegawai p5 = new Pegawai();
        p5.setData("Eka", 105, 7000000);
 
        p1.tampilkanData();
        p2.tampilkanData();
        p3.tampilkanData();
        p4.tampilkanData();
        p5.tampilkanData();
    }
}