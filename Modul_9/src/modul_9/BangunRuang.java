package modul_9;

public abstract class BangunRuang {
    public abstract double volume();
    public abstract double luasPermukaan();
    
    public double getVolume() {
        return volume();
    }
    
    public double getLuasPermukaan() {
        return luasPermukaan();
    }
}
