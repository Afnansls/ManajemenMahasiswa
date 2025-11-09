package app;

import model.Mahasiswa;
import service.MahasiswaService;

/**
 * Kelas MainApp menjalankan program manajemen data mahasiswa.
 * 
 * @author Afnan
 * @version 1.0
 */
public class MainApp {
    public static void main(String[] args) {
        MahasiswaService service = new MahasiswaService();

        Mahasiswa m1 = new Mahasiswa("2310001", "Afnan Salas", "Teknik Informatika");
        Mahasiswa m2 = new Mahasiswa("2310002", "Budi Santoso", "Sistem Informasi");

        service.tambahMahasiswa(m1);
        service.tambahMahasiswa(m2);

        System.out.println("=== Daftar Mahasiswa ===");
        service.tampilkanSemua();

        System.out.println("=== Cari Mahasiswa (2310001) ===");
        Mahasiswa hasil = service.cariMahasiswa("2310001");
        if (hasil != null) hasil.tampilkanInfo();
        else System.out.println("Mahasiswa tidak ditemukan.");
    }
}
