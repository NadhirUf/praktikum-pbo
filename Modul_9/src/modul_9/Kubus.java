package modul_9;

public class Kubus extends BangunRuang {
    double sisi = 5;

    @Override
    public double volume() {
        return sisi * sisi * sisi;
    }

    @Override
    public double luasPermukaan() {
        return 6 * sisi * sisi;
    }
}
