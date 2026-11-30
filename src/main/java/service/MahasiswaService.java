package service;

import dao.MahasiswaDAO;
import Model.ModelMahasiswa;
import java.util.List;

public class MahasiswaService {

    private MahasiswaDAO mahasiswaDAO;

    // Constructor kosong wajib ada untuk Spring
    public MahasiswaService() {
    }

    // Setter untuk Dependency Injection via Spring
    public void setMahasiswaDAO(MahasiswaDAO mahasiswaDAO) {
        this.mahasiswaDAO = mahasiswaDAO;
    }

    public void simpan(ModelMahasiswa mahasiswa) {
        mahasiswaDAO.simpan(mahasiswa);
    }

    public List<ModelMahasiswa> getAll() {
        return mahasiswaDAO.getAll();
    }

    public void update(ModelMahasiswa mahasiswa) {
        mahasiswaDAO.update(mahasiswa);
    }

    public void hapus(int id) {
        mahasiswaDAO.hapus(id);
    }
}
