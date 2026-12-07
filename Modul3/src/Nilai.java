public class Nilai {
    double nilaiUTS;
    double nilaiUAS;
    double nilaiTugas;
    double nilaiTotal;
 
    // method VOID: tugasnya MENGUBAH data, tidak perlu mengembalikan nilai
    public void setNilai(double uts, double uas, double tugas) {
        nilaiUTS = uts;
        nilaiUAS = uas;
        nilaiTugas = tugas;
    }
 
    public void hitungNilaiTotal() {
        nilaiTotal = (nilaiUTS + nilaiUAS + nilaiTugas) / 3;
    }
 
    // method RETURN: tugasnya MENGEMBALIKAN data yang sudah ada
    public double getNilaiUTS() { return nilaiUTS; }
    public double getNilaiUAS() { return nilaiUAS; }
    public double getNilaiTugas() { return nilaiTugas; }
    public double getNilaiTotal() { return nilaiTotal; }
 
    public static void main(String[] args) {
        Nilai n = new Nilai();
        n.setNilai(85, 90, 88);
        n.hitungNilaiTotal();
 
        System.out.println("Nilai UTS   : " + n.getNilaiUTS());
        System.out.println("Nilai UAS   : " + n.getNilaiUAS());
        System.out.println("Nilai Tugas : " + n.getNilaiTugas());
        System.out.println("Nilai Total : " + n.getNilaiTotal());
    }
}