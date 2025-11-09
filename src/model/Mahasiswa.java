package model;

/**
 * Kelas Mahasiswa merepresentasikan data mahasiswa.
 * 
 * @author Afnan
 * @version 1.0
 */
public class Mahasiswa {
    private String nim;
    private String nama;
    private String jurusan;

    /**
     * Konstruktor Mahasiswa.
     * 
     * @param nim NIM mahasiswa
     * @param nama Nama mahasiswa
     * @param jurusan Jurusan mahasiswa
     */
    public Mahasiswa(String nim, String nama, String jurusan) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
    }

    /** @return NIM mahasiswa */
    public String getNim() {
        return nim;
    }

    /** @param nim NIM mahasiswa */
    public void setNim(String nim) {
        this.nim = nim;
    }

    /** @return Nama mahasiswa */
    public String getNama() {
        return nama;
    }

    /** @param nama Nama mahasiswa */
    public void setNama(String nama) {
        this.nama = nama;
    }

    /** @return Jurusan mahasiswa */
    public String getJurusan() {
        return jurusan;
    }

    /** @param jurusan Jurusan mahasiswa */
    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    /** Menampilkan data mahasiswa ke konsol. */
    public void tampilkanInfo() {
        System.out.println("NIM: " + nim);
        System.out.println("Nama: " + nama);
        System.out.println("Jurusan: " + jurusan);
    }
}
