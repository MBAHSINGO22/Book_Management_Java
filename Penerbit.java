package Modul_3;

// Kelas Penerbit digunakan untuk menyimpan informasi tentang penerbit
public class Penerbit {
    // Atribut untuk menyimpan nama penerbit
    private String namaPenerbit;
    // Atribut untuk menyimpan alamat penerbit
    private String alamat;
    // Atribut untuk menyimpan tahun berdirinya penerbit
    private int tahunBerdiri;

    // Konstruktor untuk menginisialisasi objek Penerbit dengan nama, alamat, dan tahun berdirinya
    public Penerbit(String namaPenerbit, String alamat, int tahunBerdiri) {
        this.namaPenerbit = namaPenerbit;
        this.alamat = alamat;
        this.tahunBerdiri = tahunBerdiri;
    }

    // Metode getter untuk mendapatkan nama penerbit
    public String getNamaPenerbit() {
        return namaPenerbit;
    }

    // Metode getter untuk mendapatkan alamat penerbit
    public String getAlamat() {
        return alamat;
    }

    // Metode getter untuk mendapatkan tahun berdirinya penerbit
    public int getTahunBerdiri() {
        return tahunBerdiri;
    }
}
