
package Controller;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import Model.ModelMahasiswa;
import service.MahasiswaService;
import View.ViewMahasiswa;

public class MahasiswaController {

    private ViewMahasiswa view;
    private MahasiswaService service;
    private List<ModelMahasiswa> daftarMahasiswa;

    private int selectedId = -1;

    // Constructor
    public MahasiswaController(ViewMahasiswa view) {
        this.view = view;
        org.springframework.context.ApplicationContext context = new org.springframework.context.support.ClassPathXmlApplicationContext("applicationContext.xml");
        this.service = (service.MahasiswaService) context.getBean("mahasiswaService");

        initController();
        muatData();
    }

    // Mengatur event tombol
    private void initController() {

        view.getBtnSimpan().addActionListener(e -> simpanMahasiswa());

        view.getBtnUbah().addActionListener(e -> ubahMahasiswa());

        view.getBtnHapus().addActionListener(e -> hapusMahasiswa());

        // Event memilih baris tabel
        view.getTblMahasiswa().getSelectionModel()
                .addListSelectionListener(e -> {

            if (e.getValueIsAdjusting()) {
                return;
            }

            int selectedRow = view.getTblMahasiswa().getSelectedRow();

            if (selectedRow != -1 && daftarMahasiswa != null) {

                int modelRow = view.getTblMahasiswa()
                        .convertRowIndexToModel(selectedRow);

                if (modelRow >= 0 && modelRow < daftarMahasiswa.size()) {

                    ModelMahasiswa mhs = daftarMahasiswa.get(modelRow);

                    selectedId = mhs.getId();

                    view.getTxtNama().setText(mhs.getNama());
                    view.getTxtNpm().setText(mhs.getNpm());
                    view.getTxtKelas().setText(mhs.getKelas());
                }
            }
        });
    }

    // READ: Mengambil data mahasiswa
    private void muatData() {

        try {

            daftarMahasiswa = service.getAll();

            tampilkanData();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(view,
                    "Gagal mengambil data: " + e.getMessage());
        }
    }

    // CREATE: Menyimpan data mahasiswa
    private void simpanMahasiswa() {

        String nama = view.getTxtNama().getText().trim();
        String npm = view.getTxtNpm().getText().trim();
        String kelas = view.getTxtKelas().getText().trim();

        if (nama.isEmpty() || npm.isEmpty() || kelas.isEmpty()) {

            JOptionPane.showMessageDialog(view,
                    "Semua data harus diisi!");
            return;
        }

        try {

            ModelMahasiswa mahasiswa =
                    new ModelMahasiswa(npm, nama, kelas);

            service.simpan(mahasiswa);

            muatData();
            bersihkanForm();

            JOptionPane.showMessageDialog(view,
                    "Data berhasil disimpan!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(view,
                    "Gagal menyimpan data: " + e.getMessage());
        }
    }

    // UPDATE: Mengubah data mahasiswa
    private void ubahMahasiswa() {

        if (selectedId == -1) {

            JOptionPane.showMessageDialog(view,
                    "Pilih data mahasiswa terlebih dahulu!");
            return;
        }

        String nama = view.getTxtNama().getText().trim();
        String npm = view.getTxtNpm().getText().trim();
        String kelas = view.getTxtKelas().getText().trim();

        if (nama.isEmpty() || npm.isEmpty() || kelas.isEmpty()) {

            JOptionPane.showMessageDialog(view,
                    "Semua data harus diisi!");
            return;
        }

        try {

            ModelMahasiswa mahasiswa =
                    new ModelMahasiswa(npm, nama, kelas);

            mahasiswa.setId(selectedId);

            service.update(mahasiswa);

            muatData();
            bersihkanForm();

            JOptionPane.showMessageDialog(view,
                    "Data berhasil diperbarui!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(view,
                    "Gagal memperbarui data: " + e.getMessage());
        }
    }

    // DELETE: Menghapus data mahasiswa
    private void hapusMahasiswa() {

        int selectedRow = view.getTblMahasiswa().getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(view,
                    "Pilih data yang ingin dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                view,
                "Apakah Anda yakin ingin menghapus data ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int modelRow = view.getTblMahasiswa()
                    .convertRowIndexToModel(selectedRow);

            ModelMahasiswa mahasiswa = daftarMahasiswa.get(modelRow);

            service.hapus(mahasiswa.getId());

            muatData();
            bersihkanForm();

            JOptionPane.showMessageDialog(view,
                    "Data berhasil dihapus!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(view,
                    "Gagal menghapus data: " + e.getMessage());
        }
    }

    // Menampilkan data ke JTable
    private void tampilkanData() {

        JTable tabel = view.getTblMahasiswa();

        DefaultTableModel model =
                (DefaultTableModel) tabel.getModel();

        model.setRowCount(0);

        if (daftarMahasiswa == null) {
            return;
        }

        for (ModelMahasiswa mhs : daftarMahasiswa) {

            model.addRow(new Object[]{
                mhs.getNama(),
                mhs.getNpm(),
                mhs.getKelas()
            });
        }
    }

    // Membersihkan form
    private void bersihkanForm() {

        selectedId = -1;

        view.getTxtNama().setText("");
        view.getTxtNpm().setText("");
        view.getTxtKelas().setText("");

        view.getTblMahasiswa().clearSelection();
    }
}
