package modul_6;

public class PersegiPanjang extends BangunDatar {
    protected int panjang;
    protected double lebar;

    protected void hitungLuas() {
        luas = panjang * lebar;
    }

    protected double hitungKeliling() {
        keliling = 2 * (panjang + lebar);
        return keliling;
    }
}