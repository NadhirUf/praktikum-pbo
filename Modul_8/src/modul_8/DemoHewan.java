package modul_8;

public class DemoHewan {
    public static void main(String[] args) {
        Hewan hewan = new Hewan();
        Hewan kucing = new Kucing();
        Hewan elang = new Elang();

        hewan.jalan();
        kucing.jalan();
        elang.jalan();
    }
}