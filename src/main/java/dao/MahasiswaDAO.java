package dao;

import Model.ModelMahasiswa;
import config.HibernateUtil;
import Model.ModelMahasiswa;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class MahasiswaDAO {

    public void simpan(ModelMahasiswa mahasiswa) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(mahasiswa);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public List<ModelMahasiswa> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM ModelMahasiswa", ModelMahasiswa.class).list();
        }
    }

    // --- TAMBAHAN DI DOKUMENTASI P4 ---
    public void update(ModelMahasiswa mahasiswa) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(mahasiswa); // Mengubah baris data di DB berdasarkan ID
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void hapus(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            ModelMahasiswa mahasiswa = session.get(ModelMahasiswa.class, id);
            if (mahasiswa != null) {
                session.remove(mahasiswa);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}
