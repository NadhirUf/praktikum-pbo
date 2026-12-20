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
import java.time.format.DateTimeFormatter;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

/** Tab "Peminjaman": pinjam buku, kembalikan buku, dan lihat riwayat. */
public class PanelPeminjaman extends JPanel {

    private static final DateTimeFormatter FORMAT_TGL = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private final Perpustakaan perpustakaan;
    private final JComboBox<Anggota> cbAnggota = new JComboBox<>();
    private final JComboBox<Buku> cbBuku = new JComboBox<>();
    private final JSpinner spHari = new JSpinner(new SpinnerNumberModel(3, 0, 365, 1));
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"No", "Anggota", "Buku", "Tgl Pinjam", "Tgl Kembali", "Status", "Denda"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);

    public PanelPeminjaman(Perpustakaan perpustakaan) {
        this.perpustakaan = perpustakaan;
        setLayout(new BorderLayout(8, 8));

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        atas.add(new JLabel("Anggota:"));
        atas.add(cbAnggota);
        atas.add(new JLabel("Buku:"));
        atas.add(cbBuku);
        JButton btnPinjam = new JButton("Pinjam");
        atas.add(btnPinjam);

        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bawah.add(new JLabel("Lama dipinjam (hari, simulasi):"));
        bawah.add(spHari);
        JButton btnKembali = new JButton("Kembalikan Buku Terpilih");
        bawah.add(btnKembali);

        tabel.getColumnModel().getColumn(0).setMaxWidth(40);
        tabel.getColumnModel().getColumn(2).setPreferredWidth(200);

        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);

        btnPinjam.addActionListener(e -> pinjam());
        btnKembali.addActionListener(e -> kembalikan());
        refresh();
    }

    private void pinjam() {
        try {
            Anggota anggota = (Anggota) cbAnggota.getSelectedItem();
            Buku buku = (Buku) cbBuku.getSelectedItem();
            perpustakaan.pinjam(anggota, buku);
            JOptionPane.showMessageDialog(this, "Peminjaman berhasil.\nBatas pengembalian: "
                    + anggota.getBatasHari() + " hari.");
            refresh();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Perhatian",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void kembalikan() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data peminjaman di tabel terlebih dahulu",
                    "Perhatian", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Peminjaman p = perpustakaan.getDaftarPeminjaman().get(baris);
            int lamaHari = (Integer) spHari.getValue();
            int denda = perpustakaan.kembalikan(p, lamaHari);
            if (denda > 0) {
                JOptionPane.showMessageDialog(this, "Terlambat. Denda: " + Perpustakaan.rupiah(denda));
            } else {
                JOptionPane.showMessageDialog(this, "Dikembalikan tepat waktu. Tidak ada denda.");
            }
            refresh();
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Perhatian",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    /** Memperbarui isi combo box dan tabel dari data terbaru. */
    public void refresh() {
        cbAnggota.removeAllItems();
        for (Anggota a : perpustakaan.getDaftarAnggota()) {
            cbAnggota.addItem(a);
        }
        cbBuku.removeAllItems();
        for (Buku b : perpustakaan.getDaftarBuku()) {
            cbBuku.addItem(b);
        }

        model.setRowCount(0);
        int no = 1;
        for (Peminjaman p : perpustakaan.getDaftarPeminjaman()) {
            String tglKembali = p.isDikembalikan() ? p.getTglKembali().format(FORMAT_TGL) : "-";
            String status = p.isDikembalikan() ? "Dikembalikan" : "Dipinjam";
            String denda = p.isDikembalikan() ? Perpustakaan.rupiah(p.getDenda()) : "-";
            model.addRow(new Object[]{no++, p.getAnggota().getNama(), p.getBuku().getJudul(),
                p.getTglPinjam().format(FORMAT_TGL), tglKembali, status, denda});
        }
    }
}
