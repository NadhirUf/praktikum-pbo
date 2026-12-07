package modul_9;

public class Lingkaran extends methodAbstract {
    double r = 7; // jari-jari

    @Override
    public double luas() {
        return 3.14 * r * r;
    }

    @Override
    public double keliling() {
        return 2 * 3.14 * r;
    }
}
