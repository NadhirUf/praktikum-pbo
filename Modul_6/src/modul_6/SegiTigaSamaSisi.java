package modul_6;

public class SegiTigaSamaSisi extends SegiTiga {
    protected double sisi;

    protected void hitungLuas() {
        luas = (Math.sqrt(3) / 4) * sisi * sisi;
    }

    protected double hitungKeliling() {
        keliling = 3 * sisi;
        return keliling;
    }
}