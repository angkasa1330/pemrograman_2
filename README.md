# Sistem Manajemen Perpustakaan

Aplikasi Sistem Manajemen Perpustakaan berbasis console yang dikembangkan menggunakan bahasa pemrograman Java. Proyek ini dibuat sebagai implementasi konsep **Pemrograman Berorientasi Objek (PBO)**, meliputi Encapsulation, Inheritance, Polymorphism, Interface, dan Abstraction.

## Identitas Pengembang

- **Nama:** Ankatsa Sugly Corona
- **Program Studi:** Ilmu Komputer
- **Universitas:** Universitas Nahdlatul Ulama Blitar
- **Mata Kuliah:** Pemrograman Berorientasi Objek

## Deskripsi Aplikasi

Sistem Manajemen Perpustakaan merupakan aplikasi sederhana berbasis console yang digunakan untuk mengelola data buku, pengguna perpustakaan, serta transaksi peminjaman dan pengembalian buku.

Aplikasi ini memiliki dua jenis pengguna, yaitu Mahasiswa dan Dosen. Setiap jenis pengguna memiliki batas maksimal peminjaman buku yang berbeda.

Proyek ini dikembangkan dengan menerapkan konsep Pemrograman Berorientasi Objek agar setiap bagian program memiliki struktur dan tanggung jawab yang jelas serta dapat saling berinteraksi melalui objek.

## Fitur Aplikasi

Aplikasi ini memiliki beberapa fitur utama:

1. **Menampilkan Daftar Buku**
   - Menampilkan kode buku, judul, penulis, dan status ketersediaan buku.

2. **Menampilkan Daftar Pengguna**
   - Menampilkan data pengguna yang telah terdaftar.
   - Menampilkan peran pengguna, yaitu Mahasiswa atau Dosen.

3. **Menambahkan Buku**
   - Menambahkan data buku baru ke dalam sistem.

4. **Mendaftarkan Pengguna**
   - Mendaftarkan pengguna baru sebagai Mahasiswa atau Dosen.

5. **Peminjaman Buku**
   - Memproses peminjaman berdasarkan ID pengguna dan kode buku.
   - Memeriksa ketersediaan buku.
   - Memeriksa batas maksimal peminjaman pengguna.
   - Mengubah status buku menjadi tidak tersedia setelah dipinjam.

6. **Pengembalian Buku**
   - Memproses pengembalian berdasarkan kode buku.
   - Mengubah status buku menjadi tersedia kembali.
   - Mengakhiri status transaksi peminjaman.

7. **Riwayat Peminjaman**
   - Menampilkan seluruh transaksi peminjaman.
   - Menampilkan status transaksi, baik yang masih aktif maupun yang sudah dikembalikan.

## Penerapan Konsep Pemrograman Berorientasi Objek

Dalam pengembangan aplikasi ini, diterapkan lima konsep utama Pemrograman Berorientasi Objek.

### 1. Encapsulation (Enkapsulasi)

Enkapsulasi diterapkan dengan menggunakan access modifier `private` pada attribute setiap class.

Akses terhadap attribute dilakukan melalui method getter dan setter.

Contoh penerapan pada class `Buku`:

```java
private String kodeBuku;
private String judul;
private String penulis;
private boolean tersedia;

public String getJudul() {
    return judul;
}

public void setTersedia(boolean tersedia) {
    this.tersedia = tersedia;
}
```

Tujuannya adalah membatasi akses langsung terhadap data dan mengelola perubahan nilai attribute melalui method yang telah disediakan.

### 2. Inheritance (Pewarisan)

Inheritance diterapkan dengan menjadikan class `Pengguna` sebagai class induk dari `Mahasiswa` dan `Dosen`.

Contoh:

```java
public class Mahasiswa extends Pengguna {
    // Attribute dan method tambahan
}
```

```java
public class Dosen extends Pengguna {
    // Attribute dan method tambahan
}
```

Kedua class tersebut mewarisi attribute dan method umum dari class `Pengguna`, sehingga mengurangi pengulangan kode.

### 3. Polymorphism (Polimorfisme)

Polimorfisme diterapkan melalui method overriding pada class `Mahasiswa` dan `Dosen`.

Keduanya memiliki method `tampilkanPeran()` dengan implementasi yang berbeda.

Contoh:

```java
for (Pengguna pengguna : daftarPengguna) {
    pengguna.tampilkanPeran();
}
```

Meskipun menggunakan referensi bertipe `Pengguna`, program dapat menjalankan implementasi method sesuai dengan jenis objek sebenarnya.

### 4. Interface

Interface diterapkan melalui `DapatMeminjam`, yang menentukan kontrak method `getBatasPinjaman()`.

Contoh:

```java
public interface DapatMeminjam {
    int getBatasPinjaman();
}
```

Interface tersebut diimplementasikan oleh class `Mahasiswa` dan `Dosen`.

Mahasiswa memiliki batas maksimal peminjaman sebanyak 3 buku, sedangkan Dosen sebanyak 5 buku.

Dengan interface ini, aturan batas peminjaman dapat diterapkan secara berbeda pada setiap jenis pengguna.

### 5. Abstraction (Abstraksi)

Abstraksi diterapkan dengan menjadikan `Pengguna` sebagai abstract class.

Contoh:

```java
public abstract class Pengguna {
    public abstract void tampilkanPeran();
}
```

Class `Pengguna` merepresentasikan konsep umum pengguna perpustakaan dan tidak dibuat menjadi objek secara langsung.

Method abstrak `tampilkanPeran()` kemudian diimplementasikan oleh class turunannya, yaitu `Mahasiswa` dan `Dosen`.

## Struktur Project

Berikut struktur file dalam aplikasi:

```text
SistemPerpustakaan/
│
├── Buku.java
├── Pengguna.java
├── Mahasiswa.java
├── Dosen.java
├── DapatMeminjam.java
├── Peminjaman.java
├── Perpustakaan.java
├── Main.java
│
└── README.md
```

**Penjelasan setiap class:**

| Class | Deskripsi |
|---|---|
| `Buku` | Menyimpan informasi dan status ketersediaan buku. |
| `Pengguna` | Abstract class yang menjadi induk pengguna perpustakaan. |
| `Mahasiswa` | Class turunan Pengguna untuk pengguna berstatus mahasiswa. |
| `Dosen` | Class turunan Pengguna untuk pengguna berstatus dosen. |
| `DapatMeminjam` | Interface yang menentukan batas maksimal peminjaman. |
| `Peminjaman` | Menyimpan informasi dan status transaksi peminjaman. |
| `Perpustakaan` | Mengelola buku, pengguna, dan transaksi peminjaman. |
| `Main` | Titik awal program dan pengelola interaksi melalui console. |

## Cara Menjalankan Program

Untuk menjalankan aplikasi ini, pastikan perangkat telah memiliki Java Development Kit (JDK) yang terpasang.

### Persyaratan

- Java Development Kit (JDK) 8 atau versi yang lebih baru.
- Terminal atau Command Prompt.
- IDE Java seperti IntelliJ IDEA, NetBeans, atau Visual Studio Code (opsional).

### Langkah 1: Clone Repository

Buka terminal, kemudian jalankan perintah:

```bash
git clone https://github.com/USERNAME/SistemPerpustakaan.git
```

Ganti `USERNAME` dengan username GitHub pemilik repository.

### Langkah 2: Masuk ke Folder Project

```bash
cd SistemPerpustakaan
```

### Langkah 3: Compile Program

Jalankan perintah berikut:

```bash
javac *.java
```

Perintah tersebut digunakan untuk mengompilasi seluruh file Java dalam project.

### Langkah 4: Jalankan Program

Setelah proses kompilasi berhasil, jalankan:

```bash
java Main
```

Aplikasi akan menampilkan menu utama pada terminal atau console.

## Contoh Tampilan Aplikasi

```text
========================================
       SISTEM MANAJEMEN PERPUSTAKAAN
========================================

1. Tampilkan Daftar Buku
2. Tampilkan Daftar Pengguna
3. Tambahkan Buku
4. Daftarkan Pengguna
5. Pinjam Buku
6. Kembalikan Buku
7. Riwayat Peminjaman
0. Keluar

========================================
Pilih menu:
```

## Keterbatasan Aplikasi

Aplikasi ini masih merupakan proyek pembelajaran dengan beberapa keterbatasan:

- Data hanya disimpan sementara menggunakan `ArrayList` dan akan hilang ketika program ditutup.
- Belum menggunakan database.
- Belum memiliki sistem autentikasi pengguna.
- Belum terdapat fitur tanggal jatuh tempo dan denda keterlambatan.
- Validasi duplikasi ID pengguna dan kode buku masih perlu dikembangkan.

## Penutup

Proyek Sistem Manajemen Perpustakaan ini dikembangkan sebagai bentuk penerapan konsep dasar Pemrograman Berorientasi Objek menggunakan Java.

Melalui proyek ini, diharapkan pemahaman mengenai enkapsulasi, inheritance, polimorfisme, interface, dan abstraksi dapat diterapkan dalam sebuah program yang memiliki struktur dan fungsi nyata.

---

**Developed by:** Ankatsa Sugly Corona  
**Universitas Nahdlatul Ulama Blitar**  
**Program Studi Ilmu Komputer**
