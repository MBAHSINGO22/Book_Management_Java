package Modul_3;

// Kelas Main digunakan untuk menjalankan program
public class BukuMain {
    public static void main(String[] args) {
        // Membuat objek penerbit
        Penerbit penerbit = new Penerbit("PT.MBAH SINGO", "Jl. Bali, Jakarta", 2000);

        // Membuat objek buku
        Buku buku = new Buku("BK001", "BELAJAR JAVA", "Eugenius Kriswinar", 2015, penerbit);

        // Menampilkan obyek buku lengkap dengan identitas penerbitnya
        buku.tampilkanBuku();
    }
}
