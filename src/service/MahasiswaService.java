package service;

import java.util.ArrayList;
import java.util.List;
import model.Mahasiswa;

/**
 * Kelas MahasiswaService bertanggung jawab untuk mengelola data mahasiswa.
 * Termasuk menambah, menampilkan, dan mencari mahasiswa.
 * 
 * @author Afnan
 * @version 1.0
 */
public class MahasiswaService {
    private List<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    /** Menambahkan mahasiswa ke dalam daftar. */
    public void tambahMahasiswa(Mahasiswa mhs) {
        daftarMahasiswa.add(mhs);
    }

    /** Menampilkan semua data mahasiswa. */
    public void tampilkanSemua() {
        for (Mahasiswa m : daftarMahasiswa) {
            m.tampilkanInfo();
            System.out.println("--------------------");
        }
    }

    /**
     * Mencari mahasiswa berdasarkan NIM.
     * @param nim NIM mahasiswa
     * @return Mahasiswa dengan NIM yang cocok atau null jika tidak ditemukan
     */
    public Mahasiswa cariMahasiswa(String nim) {
        for (Mahasiswa m : daftarMahasiswa) {
            if (m.getNim().equals(nim)) {
                return m;
            }
        }
        return null;
    }
}
