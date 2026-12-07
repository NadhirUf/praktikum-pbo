package modul_10;

public class Lampu implements ActivityLampu {
    public int statusLampu;

    @Override
    public void matikanLampu() {
        if (statusLampu == LAMPU_MATI) {
            System.out.println("Lampu sudah dalam kondisi mati");
        } else {
            statusLampu = LAMPU_MATI;
            System.out.println("Lampu sudah dimatikan");
        }
    }

    @Override
    public void hidupkanLampu() {
        if (statusLampu == LAMPU_HIDUP) {
            System.out.println("Lampu sudah dalam kondisi menyala");
        } else {
            statusLampu = LAMPU_HIDUP;
            System.out.println("Lampu sudah dinyalakan\n***");
        }
    }

    @Override
    public void redupkanLampu() {
        if (statusLampu == LAMPU_REDUP) {
            System.out.println("Lampu sudah dalam kondisi redup");
        } else if (statusLampu == LAMPU_MATI) {
            System.out.println("Lampu mati, nyalakan dulu");
        } else {
            statusLampu = LAMPU_REDUP;
            System.out.println("Lampu sudah diredupkan\n*");
        }
    }

    public int setSaklar(int saklar) {
        return statusLampu = saklar;
    }
}