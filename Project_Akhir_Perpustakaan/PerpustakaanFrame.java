/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mbp
 */
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;

/**
 * Jendela utama aplikasi -> turunan JFrame (INHERITANCE).
 * Berisi tiga tab: Buku, Anggota, dan Peminjaman.
 */
public class PerpustakaanFrame extends JFrame {

    public PerpustakaanFrame(Perpustakaan perpustakaan) {
        super("Aplikasi Perpustakaan");
        setSize(900, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        PanelBuku panelBuku = new PanelBuku(perpustakaan);
        PanelAnggota panelAnggota = new PanelAnggota(perpustakaan);
        PanelPeminjaman panelPeminjaman = new PanelPeminjaman(perpustakaan);

        JTabbedPane tab = new JTabbedPane();
        tab.addTab("Data Buku", panelBuku);
        tab.addTab("Data Anggota", panelAnggota);
        tab.addTab("Peminjaman", panelPeminjaman);
        // Setiap pindah tab, data diperbarui agar selalu sinkron
        tab.addChangeListener(e -> {
            panelBuku.refresh();
            panelAnggota.refresh();
            panelPeminjaman.refresh();
        });
        add(tab);

        // Menu bar (sama seperti materi JMenu di Modul 12)
        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        itemKeluar.addActionListener(e -> System.exit(0));
        menuFile.add(itemKeluar);

        JMenu menuBantuan = new JMenu("Bantuan");
        JMenuItem itemTentang = new JMenuItem("Tentang");
        itemTentang.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Aplikasi Perpustakaan\nProject Pemrograman Berorientasi Object\n"
                + "Muhammad Nadhir'Ufairoh - L200250027"));
        menuBantuan.add(itemTentang);

        menuBar.add(menuFile);
        menuBar.add(menuBantuan);
        setJMenuBar(menuBar);
    }
}
