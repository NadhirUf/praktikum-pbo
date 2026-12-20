/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mbp
 */
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/** Tab "Data Buku" -> turunan JPanel (INHERITANCE pada GUI). */
public class PanelBuku extends JPanel {

    private final Perpustakaan perpustakaan;
    private final JTextField tfKode = new JTextField(6);
    private final JTextField tfJudul = new JTextField(16);
    private final JTextField tfPenulis = new JTextField(12);
    private final JTextField tfStok = new JTextField(3);
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Kode", "Judul", "Penulis", "Stok"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // tabel hanya untuk dibaca
        }
    };
    private final JTable tabel = new JTable(model);

    public PanelBuku(Perpustakaan perpustakaan) {
        this.perpustakaan = perpustakaan;
        setLayout(new BorderLayout(8, 8));

        // --- form input di atas ---
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("Kode:"));
        form.add(tfKode);
        form.add(new JLabel("Judul:"));
        form.add(tfJudul);
        form.add(new JLabel("Penulis:"));
        form.add(tfPenulis);
        form.add(new JLabel("Stok:"));
        form.add(tfStok);
        JButton btnTambah = new JButton("Tambah Buku");
        form.add(btnTambah);

        // --- tombol di bawah ---
        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnHapus = new JButton("Hapus Buku Terpilih");
        bawah.add(btnHapus);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);

        btnTambah.addActionListener(e -> tambahBuku());
        btnHapus.addActionListener(e -> hapusBuku());
        refresh();
    }

    private void tambahBuku() {
        try {
            int stok = Integer.parseInt(tfStok.getText().trim());
            perpustakaan.tambahBuku(new Buku(tfKode.getText(), tfJudul.getText(),
                    tfPenulis.getText(), stok));
            tfKode.setText("");
            tfJudul.setText("");
            tfPenulis.setText("");
            tfStok.setText("");
            refresh();
        } catch (NumberFormatException ex) {
            pesan("Stok harus berupa angka");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            pesan(ex.getMessage());
        }
    }

    private void hapusBuku() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            pesan("Pilih buku di tabel terlebih dahulu");
            return;
        }
        try {
            perpustakaan.hapusBuku(perpustakaan.getDaftarBuku().get(baris));
            refresh();
        } catch (IllegalStateException ex) {
            pesan(ex.getMessage());
        }
    }

    /** Mengisi ulang tabel dari data terbaru. */
    public void refresh() {
        model.setRowCount(0);
        for (Buku b : perpustakaan.getDaftarBuku()) {
            model.addRow(new Object[]{b.getKode(), b.getJudul(), b.getPenulis(), b.getStok()});
        }
    }

    private void pesan(String teks) {
        JOptionPane.showMessageDialog(this, teks, "Perhatian", JOptionPane.WARNING_MESSAGE);
    }
}
