package Modul_3;

// Kelas Buku digunakan untuk menyimpan informasi tentang buku
public class Buku {
    // Atribut untuk menyimpan kode buku
    private String kodeBuku;
    // Atribut untuk menyimpan judul buku
    private String judul;
    // Atribut untuk menyimpan nama pengarang buku
    private String namaPengarang;
    // Atribut untuk menyimpan tahun terbit buku
    private int tahunTerbit;
    // Atribut untuk menyimpan objek Penerbit yang terkait dengan buku
    private Penerbit penerbit;

    // Konstruktor untuk menginisialisasi objek Buku dengan kode, judul, nama pengarang, tahun terbit, dan penerbit
    public Buku(String kodeBuku, String judul, String namaPengarang, int tahunTerbit, Penerbit penerbit) {
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.namaPengarang = namaPengarang;
        this.tahunTerbit = tahunTerbit;
        this.penerbit = penerbit;
    }

    // Metode untuk menampilkan informasi buku lengkap dengan identitas penerbitnya
    public void tampilkanBuku() {
        System.out.println("Kode Buku: " + kodeBuku);
        System.out.println("Judul: " + judul);
        System.out.println("Nama Pengarang: " + namaPengarang);
        System.out.println("Tahun Terbit: " + tahunTerbit);
        System.out.println("Penerbit: " + penerbit.getNamaPenerbit());
        System.out.println("Alamat Penerbit: " + penerbit.getAlamat());
        System.out.println("Tahun Berdiri Penerbit: " + penerbit.getTahunBerdiri());

        // Mengevaluasi apakah buku tersebut lama atau baru berdasarkan tahun terbit
        if (tahunTerbit <= 2019 - 5) {
            System.out.println("BUKU LAMA");
        } else {
            System.out.println("BUKU BARU");
        }
    }
}


