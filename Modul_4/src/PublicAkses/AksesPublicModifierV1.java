package PublicAkses;

import Public.PublicModifier;

public class AksesPublicModifierV1 {
    public static void main(String[] args) {
        PublicModifier pm = new PublicModifier();
        pm.tambah();     // 2 + 5 + 9 = 16
        pm.kurang();     // 2 - 5 - 9 = -12
        pm.kali();       // 2 * 5 * 9 = 90
        pm.bagi();       // 2 / 5 / 9 = 0.0444...
        pm.rataRata();   // (2+5+9)/3 = 5.333...
    }
}