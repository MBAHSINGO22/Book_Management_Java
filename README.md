# 📝 Book Management Java

Sistem Pengelolaan Informasi Buku di Java  
Proyek Java yang mengimplementasikan aplikas untuk mengelola informasi buku dan penerbit dengan hubungan **komposisi**.

---

## 📖 Deskripsi Proyek
Proyek pembelajaran Java yang mengimplementasikan sistem pengelolaan informasi buku dan penerbit menggunakan konsep OOP.  

Proyek ini berfokus pada:
- 📊 **Penerbit.java**: Kelas untuk merepresentasikan penerbit dengan atribut `nama`, `alamat`, dan `tahun berdiri`.
- 🔍 **Buku.java**: Kelas utama untuk merepresentasikan buku dengan atribut `kode buku`, `judul`, `pengarang`, `tahun terbit`, dan objek `Penerbit`.
- 🛠️ **BukuMain.java**: Kelas utama untuk menguji sistem dengan membuat objek penerbit dan buku, serta menampilkan informasi lengkap.


---

## 🧠 Teknologi
- Java (JDK 8+)

---

## 📂 Struktur File
```
Book_Management_Java/
├── src/Modul_3/
├── BukuMain.java           # 🛠️ Kelas utama untuk pengujian
├── Buku.java               # 🔍 Kelas untuk pengelolaan buku
├── Penerbit.java           # 📊 Kelas untuk data penerbit
```
---

## 🟢 Catatan
- Program menggunakan **data statis** untuk membuat objek penerbit dan buku.  
- Status buku ditentukan berdasarkan tahun terbit:
  - Buku Lama: `tahun ≤ 2014`
  - Buku Baru: `tahun > 2014`  

---

## 📈 Contoh Output
```
Kode Buku: BK001
Judul: BELAJAR JAVA
Nama Pengarang: Eugenius Kriswinar
Tahun Terbit: 2015
Penerbit: PT.MBAH SINGO
Alamat Penerbit: Jl. Bali, Jakarta
Tahun Berdiri Penerbit: 2000
BUKU BARU
```

---

## 👨‍💻 Pengembang
**MBAHSINGO22**  
🔗 [GitHub](https://github.com/MBAHSINGO22)
