
package UTS;

public class Peminjaman {

    // Attribute
    private Pengguna pengguna;
    private Buku buku;
    private boolean aktif;

    // Constructor
    public Peminjaman(Pengguna pengguna, Buku buku) {

        this.pengguna = pengguna;
        this.buku = buku;
        this.aktif = true;
    }

    // Getter
    public Pengguna getPengguna() {
        return pengguna;
    }

    public Buku getBuku() {
        return buku;
    }

    public boolean isAktif() {
        return aktif;
    }

    // Mengakhiri transaksi
    public void tandaiDikembalikan() {
        this.aktif = false;
    }
}