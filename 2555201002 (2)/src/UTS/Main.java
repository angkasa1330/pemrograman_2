
package UTS;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Membuat objek perpustakaan
        Perpustakaan perpus = new Perpustakaan();

        // Menambahkan data awal untuk pengujian
        isiDataAwal(perpus);

        boolean berjalan = true;

        // Perulangan menu utama
        while (berjalan) {

            tampilkanMenu();

            int pilihan = bacaAngka(input, "Pilih menu: ");

            switch (pilihan) {

                case 1:
                    perpus.tampilkanDaftarBuku();
                    break;

                case 2:
                    perpus.tampilkanDaftarPengguna();
                    break;

                case 3:
                    tambahBuku(input, perpus);
                    break;

                case 4:
                    tambahPengguna(input, perpus);
                    break;

                case 5:
                    menuPinjam(input, perpus);
                    break;

                case 6:
                    menuKembali(input, perpus);
                    break;

                case 7:
                    perpus.tampilkanRiwayatPeminjaman();
                    break;

                case 0:
                    System.out.println("Terima kasih telah menggunakan aplikasi!");
                    berjalan = false;
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

            System.out.println();
        }

        input.close();
    }


    // Menampilkan menu
    public static void tampilkanMenu() {

        System.out.println("========================================");
        System.out.println("       SISTEM MANAJEMEN PERPUSTAKAAN");
        System.out.println("========================================");

        System.out.println("1. Tampilkan Daftar Buku");
        System.out.println("2. Tampilkan Daftar Pengguna");
        System.out.println("3. Tambahkan Buku");
        System.out.println("4. Daftarkan Pengguna");
        System.out.println("5. Pinjam Buku");
        System.out.println("6. Kembalikan Buku");
        System.out.println("7. Riwayat Peminjaman");
        System.out.println("0. Keluar");

        System.out.println("========================================");
    }


    // Membaca input angka
    public static int bacaAngka(Scanner input, String pesan) {

        while (true) {

            System.out.print(pesan);

            String teks = input.nextLine();

            try {
                return Integer.parseInt(teks.trim());

            } catch (NumberFormatException e) {

                System.out.println("Masukkan angka yang valid!");
            }
        }
    }


    // Menambahkan data awal
    public static void isiDataAwal(Perpustakaan perpus) {

        Buku buku1 = new Buku(
            "B001", "Pemrograman Java", "Budi", true
        );

        Buku buku2 = new Buku(
            "B002", "Algoritma dan Struktur Data", "Andi", true
        );

        Buku buku3 = new Buku(
            "B003", "Dasar-Dasar Komputer", "Citra", true
        );

        perpus.tambahBuku(buku1);
        perpus.tambahBuku(buku2);
        perpus.tambahBuku(buku3);

        Mahasiswa mhs = new Mahasiswa(
            "U001", "Rifki", "12345", "Ilmu Komputer"
        );

        Dosen dosen = new Dosen(
            "U002", "Pak Budi", "67890", "Pemrograman"
        );

        perpus.tambahPengguna(mhs);
        perpus.tambahPengguna(dosen);
    }


    // Menambahkan buku baru
    public static void tambahBuku(
        Scanner input, Perpustakaan perpus) {

        System.out.println("\n=== TAMBAH BUKU ===");

        System.out.print("Kode buku: ");
        String kode = input.nextLine();

        System.out.print("Judul buku: ");
        String judul = input.nextLine();

        System.out.print("Penulis: ");
        String penulis = input.nextLine();

        Buku buku = new Buku(
            kode, judul, penulis, true
        );

        perpus.tambahBuku(buku);
    }


    // Mendaftarkan pengguna baru
    public static void tambahPengguna(
        Scanner input, Perpustakaan perpus) {

        System.out.println("\n=== DAFTAR PENGGUNA ===");

        System.out.println("1. Mahasiswa");
        System.out.println("2. Dosen");

        int jenis = bacaAngka(input, "Pilih jenis pengguna: ");

        System.out.print("ID pengguna: ");
        String id = input.nextLine();

        System.out.print("Nama: ");
        String nama = input.nextLine();

        if (jenis == 1) {

            System.out.print("NIM: ");
            String nim = input.nextLine();

            System.out.print("Program studi: ");
            String prodi = input.nextLine();

            Mahasiswa mhs = new Mahasiswa(
                id, nama, nim, prodi
            );

            perpus.tambahPengguna(mhs);

        } else if (jenis == 2) {

            System.out.print("NIDN: ");
            String nidn = input.nextLine();

            System.out.print("Bidang keahlian: ");
            String bidang = input.nextLine();

            Dosen dosen = new Dosen(
                id, nama, nidn, bidang
            );

            perpus.tambahPengguna(dosen);

        } else {

            System.out.println("Jenis pengguna tidak tersedia!");
        }
    }


    // Menu peminjaman
    public static void menuPinjam(
        Scanner input, Perpustakaan perpus) {

        System.out.println("\n=== PEMINJAMAN BUKU ===");

        System.out.print("ID pengguna: ");
        String id = input.nextLine();

        System.out.print("Kode buku: ");
        String kode = input.nextLine();

        perpus.pinjamBuku(id, kode);
    }


    // Menu pengembalian
    public static void menuKembali(
        Scanner input, Perpustakaan perpus) {

        System.out.println("\n=== PENGEMBALIAN BUKU ===");

        System.out.print("Kode buku: ");
        String kode = input.nextLine();

        perpus.kembalikanBuku(kode);
    }

}