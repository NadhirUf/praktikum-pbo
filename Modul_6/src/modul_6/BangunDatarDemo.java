package modul_6;

public class BangunDatarDemo {
    public static void main(String[] args) {

        Persegi persegi = new Persegi();
        persegi.sisi = 5;
        persegi.hitungLuas();
        persegi.hitungKeliling();
        System.out.println("=== Persegi ===");
        System.out.println("Luas     : " + persegi.luas);
        System.out.println("Keliling : " + persegi.keliling);

        PersegiPanjang persegiPanjang = new PersegiPanjang();
        persegiPanjang.panjang = 8;
        persegiPanjang.lebar = 4;
        persegiPanjang.hitungLuas();
        persegiPanjang.hitungKeliling();
        System.out.println("\n=== Persegi Panjang ===");
        System.out.println("Luas     : " + persegiPanjang.luas);
        System.out.println("Keliling : " + persegiPanjang.keliling);

        SegiTigaSamaKaki samaKaki = new SegiTigaSamaKaki();
        samaKaki.alas = 6;
        samaKaki.sisiMiring = 5;
        samaKaki.hitungLuas();
        samaKaki.hitungKeliling();
        System.out.println("\n=== Segitiga Sama Kaki ===");
        System.out.println("Luas     : " + samaKaki.luas);
        System.out.println("Keliling : " + samaKaki.keliling);

        SegiTigaSamaSisi samaSisi = new SegiTigaSamaSisi();
        samaSisi.sisi = 6;
        samaSisi.hitungLuas();
        samaSisi.hitungKeliling();
        System.out.println("\n=== Segitiga Sama Sisi ===");
        System.out.println("Luas     : " + samaSisi.luas);
        System.out.println("Keliling : " + samaSisi.keliling);
    }
}

































































































