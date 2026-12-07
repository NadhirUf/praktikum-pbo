package modul_9;

public class MainBangunRuang {
    public static void main(String[] args) {
        Kubus kbs = new Kubus();
        System.out.println("Kubus -> Volume: " + kbs.getVolume() + " | Luas Permukaan: " + kbs.getLuasPermukaan());

        Balok blk = new Balok();
        System.out.println("Balok -> Volume: " + blk.getVolume() + " | Luas Permukaan: " + blk.getLuasPermukaan());

        Bola bla = new Bola();
        System.out.println("Bola -> Volume: " + bla.getVolume() + " | Luas Permukaan: " + bla.getLuasPermukaan());

        Kerucut krc = new Kerucut();
        System.out.println("Kerucut -> Volume: " + krc.getVolume() + " | Luas Permukaan: " + krc.getLuasPermukaan());

        PrismaSegitiga prs = new PrismaSegitiga();
        System.out.println("Prisma Segitiga -> Volume: " + prs.getVolume() + " | Luas Permukaan: " + prs.getLuasPermukaan());
    }
}
