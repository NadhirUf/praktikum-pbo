package modul7;

public class Karyawan {
    private String nama;
    private float gaji;
    private int usia;
    
    // Getter
    public String getNama() { return nama; }
    // Setter
    public void setNama(String nama) { this.nama = nama; }
    
    // Getter
    public float getGaji() { return gaji; }
    // Setter
    public void setGaji(float gaji) { this.gaji = gaji; }
    
    // Getter
    public int getUsia() { return usia; }
    //Setter
    public void setUsia(int usia) { this.usia = usia; }
    
} 

class Manager extends Karyawan {
    private float jamKerja = 7.5f;
        
    public float jamKerja() {
        return jamKerja;
    }
        
    public float getGajiManager () {
        return getGaji() * 2;
    }
        
    public void setJamKerja(float jamKerja) {
        this.jamKerja = jamKerja;
    }
}