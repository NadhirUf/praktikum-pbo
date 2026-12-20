/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mbp
 */
import javax.swing.SwingUtilities;

/** Titik awal program. Jalankan class ini. */
public class Main {

    public static void main(String[] args) {
        Perpustakaan perpustakaan = new Perpustakaan();
        perpustakaan.isiDataContoh();

        // Swing sebaiknya dijalankan di thread khusus GUI
        SwingUtilities.invokeLater(() -> new PerpustakaanFrame(perpustakaan).setVisible(true));
    }
}
