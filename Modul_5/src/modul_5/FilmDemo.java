package modul_5;

public class FilmDemo {
    public static void main(String[] args) {
        Film f1 = new Film();                                  // pakai default constructor
        Film f2 = new Film("Laskar Pelangi", "Drama", 2008);    // pakai parameterized constructor

        f1.tampilkan();
        f2.tampilkan();
    }
}