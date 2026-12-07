package modul_9;

public class Kerucut extends BangunRuang {
    double r = 6;
    double tinggi = 8;

    @Override
    public double volume() {
        return (1.0 / 3.0) * 3.14 * r * r * tinggi;
    }

    @Override
    public double luasPermukaan() {
        double s = Math.sqrt((r * r) + (tinggi * tinggi));
        // Jika hanya luas selimut: return 3.14 * r * s;
        return 3.14 * r * (r + s);
    }
}
