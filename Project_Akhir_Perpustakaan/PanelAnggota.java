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
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/** Tab "Data Anggota". */
public class PanelAnggota extends JPanel {

    private final Perpustakaan perpustakaan;
    private final JTextField tfId = new JTextField(6);
    private final JTextField tfNama = new JTextField(16);
    private final JComboBox<String> cbTipe = new JComboBox<>(new String[]{"Mahasiswa", "Dosen"});
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Nama", "Tipe", "Batas Buku", "Batas Hari", "Denda/Hari", "Sedang Dipinjam"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);

    public PanelAnggota(Perpustakaan perpustakaan) {
        this.perpustakaan = perpustakaan;
        setLayout(new BorderLayout(8, 8));

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("ID:"));
        form.add(tfId);
        form.add(new JLabel("Nama:"));
        form.add(tfNama);
        form.add(new JLabel("Tipe:"));
        form.add(cbTipe);
        JButton btnTambah = new JButton("Tambah Anggota");
        form.add(btnTambah);

        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnHapus = new JButton("Hapus Anggota Terpilih");
        bawah.add(btnHapus);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);

        btnTambah.addActionListener(e -> tambahAnggota());
        btnHapus.addActionListener(e -> hapusAnggota());
        refresh();
    }

    private void tambahAnggota() {
        try {
            String id = tfId.getText();
            String nama = tfNama.getText();
            // POLYMORPHISM: variabel bertipe Anggota, objeknya bisa Mahasiswa atau Dosen
            Anggota anggota;
            if (cbTipe.getSelectedItem().equals("Mahasiswa")) {
                anggota = new Mahasiswa(id, nama);
            } else {
                anggota = new Dosen(id, nama);
            }
            perpustakaan.tambahAnggota(anggota);
            tfId.setText("");
            tfNama.setText("");
            refresh();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            pesan(ex.getMessage());
        }
    }

    private void hapusAnggota() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            pesan("Pilih anggota di tabel terlebih dahulu");
            return;
        }
        try {
            perpustakaan.hapusAnggota(perpustakaan.getDaftarAnggota().get(baris));
            refresh();
        } catch (IllegalStateException ex) {
            pesan(ex.getMessage());
        }
    }

    public void refresh() {
        model.setRowCount(0);
        for (Anggota a : perpustakaan.getDaftarAnggota()) {
            model.addRow(new Object[]{a.getId(), a.getNama(), a.getTipe(), a.getBatasBuku(),
                a.getBatasHari() + " hari", Perpustakaan.rupiah(a.getDendaPerHari()),
                a.getJumlahPinjam()});
        }
    }

    private void pesan(String teks) {
        JOptionPane.showMessageDialog(this, teks, "Perhatian", JOptionPane.WARNING_MESSAGE);
    }
}
