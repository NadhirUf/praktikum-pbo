package modul_9;

public class Bola extends BangunRuang {
    double r = 7;

    @Override
    public double volume() {
        return (4.0 / 3.0) * 3.14 * r * r * r;
    }

    @Override
    public double luasPermukaan() {
        return 4 * 3.14 * r * r;
    }
}
