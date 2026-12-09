
package UTS;

import java.util.ArrayList;

public class Perpustakaan {

    // Menyimpan daftar buku
    private ArrayList<Buku> daftarBuku;

    // Menyimpan daftar pengguna
    private ArrayList<Pengguna> daftarPengguna;
    
    private ArrayList<Peminjaman> daftarPeminjaman;

    // Constructor
    public Perpustakaan() {
        daftarBuku = new ArrayList<>();
        daftarPengguna = new ArrayList<>();
        daftarPeminjaman = new ArrayList<>();
    }

    // Menambahkan buku
    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);

        System.out.println("Buku berhasil ditambahkan!");
    }
    
    private Buku cariBuku(String kodeBuku) {

        for (Buku buku : daftarBuku) {

            if (buku.getKodeBuku().equals(kodeBuku)) {
                return buku;
            }
        }

        return null;
    }

    // Menambahkan pengguna
    public void tambahPengguna(Pengguna pengguna) {
        daftarPengguna.add(pengguna);

        System.out.println("Pengguna berhasil didaftarkan!");
    }
    
    private Pengguna cariPengguna(String idPengguna) {

        for (Pengguna pengguna : daftarPengguna) {

            if (pengguna.getIdPengguna().equals(idPengguna)) {
                return pengguna;
            }
        }

        return null;
    }

    // Menampilkan daftar buku
    public void tampilkanDaftarBuku() {

        System.out.println("\n=== DAFTAR BUKU ===");

        if (daftarBuku.isEmpty()) {
            System.out.println("Belum ada buku.");
            return;
        }

        for (Buku buku : daftarBuku) {

            System.out.println("Kode: " + buku.getKodeBuku());
            System.out.println("Judul: " + buku.getJudul());
            System.out.println("Penulis: " + buku.getPenulis());

            String status = buku.isTersedia()
                    ? "Tersedia"
                    : "Dipinjam";

            System.out.println("Status: " + status);
            System.out.println("--------------------");
        }
    }

    // Menampilkan daftar pengguna
    public void tampilkanDaftarPengguna() {

        System.out.println("\n=== DAFTAR PENGGUNA ===");

        if (daftarPengguna.isEmpty()) {
            System.out.println("Belum ada pengguna.");
            return;
        }

        for (Pengguna pengguna : daftarPengguna) {

            System.out.println("ID: " + pengguna.getIdPengguna());
            System.out.println("Nama: " + pengguna.getNama());

            pengguna.tampilkanPeran();

            System.out.println("--------------------");
        }
    }
    
    private int hitungPeminjamanAktif(String idPengguna) {

        int jumlah = 0;

        for (Peminjaman p : daftarPeminjaman) {

            if (p.isAktif() &&
                p.getPengguna().getIdPengguna().equals(idPengguna)) {

                jumlah++;
            }
        }

        return jumlah;
    }
    
    public void pinjamBuku(String idPengguna, String kodeBuku) {

        // Mencari pengguna
        Pengguna pengguna = cariPengguna(idPengguna);

        if (pengguna == null) {
            System.out.println("Pengguna tidak ditemukan!");
            return;
        }

        // Mencari buku
        Buku buku = cariBuku(kodeBuku);

        if (buku == null) {
            System.out.println("Buku tidak ditemukan!");
            return;
        }

        // Memeriksa ketersediaan buku
        if (!buku.isTersedia()) {
            System.out.println("Buku sedang dipinjam!");
            return;
        }

        // Memastikan pengguna memiliki hak meminjam
        if (!(pengguna instanceof DapatMeminjam)) {
            System.out.println("Pengguna tidak memiliki hak meminjam!");
            return;
        }

        // Mengambil batas peminjaman dari interface
        DapatMeminjam aturan = (DapatMeminjam) pengguna;

        int jumlahAktif = hitungPeminjamanAktif(idPengguna);

        // Memeriksa batas peminjaman
        if (jumlahAktif >= aturan.getBatasPinjaman()) {

            System.out.println("Batas peminjaman sudah tercapai!");
            return;
        }

        // Membuat transaksi
        Peminjaman transaksi = new Peminjaman(pengguna, buku);

        daftarPeminjaman.add(transaksi);

        // Mengubah status buku
        buku.setTersedia(false);

        System.out.println("Peminjaman berhasil!");
        System.out.println("Peminjam: " + pengguna.getNama());
        System.out.println("Buku: " + buku.getJudul());
    }
    
    public void kembalikanBuku(String kodeBuku) {

        for (Peminjaman p : daftarPeminjaman) {

            if (p.isAktif() &&
                p.getBuku().getKodeBuku().equals(kodeBuku)) {

                // Mengakhiri transaksi
                p.tandaiDikembalikan();

                // Mengubah status buku
                p.getBuku().setTersedia(true);

                System.out.println("Buku berhasil dikembalikan!");
                System.out.println("Peminjam: " +
                                   p.getPengguna().getNama());
                System.out.println("Buku: " +
                                   p.getBuku().getJudul());

                return;
            }
        }

        System.out.println("Tidak ada transaksi peminjaman aktif untuk buku tersebut!");
    }
    
    public void tampilkanRiwayatPeminjaman() {

        System.out.println("\n=== RIWAYAT PEMINJAMAN ===");

        if (daftarPeminjaman.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        for (Peminjaman p : daftarPeminjaman) {

            System.out.println("Peminjam: " +
                               p.getPengguna().getNama());

            System.out.println("Buku: " +
                               p.getBuku().getJudul());

            String status = p.isAktif()
                    ? "Masih dipinjam"
                    : "Sudah dikembalikan";

            System.out.println("Status: " + status);
            System.out.println("-------------------------");
        }
    }
}