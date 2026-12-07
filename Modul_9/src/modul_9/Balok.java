package modul_9;

public class Balok extends BangunRuang {
    double panjang = 8;
    double lebar = 4;
    double tinggi = 5;

    @Override
    public double volume() {
        return panjang * lebar * tinggi;
    }

    @Override
    public double luasPermukaan() {
        return 2 * ((panjang * lebar) + (panjang * tinggi) + (lebar * tinggi));
    }
}
