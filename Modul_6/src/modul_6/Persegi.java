package modul_6;

public class Persegi extends BangunDatar {
    protected double sisi;

    protected void hitungLuas() {
        luas = sisi * sisi;
    }

    protected double hitungKeliling() {
        keliling = 4 * sisi;
        return keliling;
    }
}