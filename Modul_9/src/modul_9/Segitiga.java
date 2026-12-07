package modul_9;

public class Segitiga extends methodAbstract {
    double alas = 6;
    double tinggi = 4;
    double sisiB = 5;
    double sisiC = 5;

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }

    @Override
    public double keliling() {
        return alas + sisiB + sisiC;
    }
}
