package modul_9;

public class PrismaSegitiga extends BangunRuang {
    double alasSegitiga = 3;
    double tinggiSegitiga = 4;
    double sisiMiringSegitiga = 5;
    double tinggiPrisma = 10;

    @Override
    public double volume() {
        double luasAlas = 0.5 * alasSegitiga * tinggiSegitiga;
        return luasAlas * tinggiPrisma;
    }

    @Override
    public double luasPermukaan() {
        double luasAlas = 0.5 * alasSegitiga * tinggiSegitiga;
        double kelilingAlas = alasSegitiga + tinggiSegitiga + sisiMiringSegitiga;
        return (2 * luasAlas) + (kelilingAlas * tinggiPrisma);
    }
}
