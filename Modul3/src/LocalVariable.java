public class LocalVariable {
    int umur; 

    public void hitungUsia() {
        int tahunSekarang = 2019;
        int tahunLahir = 1993;
        umur = tahunSekarang - tahunLahir;
        System.out.println("Usia saya : " + umur);
    }

    public void beratBadan() {
        double beratLahir = 3.0;
        double beratBadan = beratLahir + (umur / 2);
        System.out.println("Berat badan : " + beratBadan + " kg");
    }

    public static void main(String[] args) {
        LocalVariable lv = new LocalVariable();
        lv.hitungUsia();
        lv.beratBadan();
    }
}