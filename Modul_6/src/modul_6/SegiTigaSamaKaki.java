package modul_6;

public class SegiTigaSamaKaki extends SegiTiga {
    protected double sisiMiring;

    protected void hitungLuas() {
        double tinggi = Math.sqrt((sisiMiring * sisiMiring) - ((alas / 2) * (alas / 2)));
        luas = 0.5 * alas * tinggi;
    }

    protected double hitungKeliling() {
        keliling = alas + (2 * sisiMiring);
        return keliling;
    }
}