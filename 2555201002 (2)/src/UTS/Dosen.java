
package UTS;

public class Dosen extends Pengguna implements DapatMeminjam {

    // Attribute khusus dosen
    private String nidn;
    private String bidangKeahlian;

    // Constructor
    public Dosen(String idPengguna, String nama,
                 String nidn, String bidangKeahlian) {

        super(idPengguna, nama);

        this.nidn = nidn;
        this.bidangKeahlian = bidangKeahlian;
    }

    // Getter
    public String getNidn() {
        return nidn;
    }

    public String getBidangKeahlian() {
        return bidangKeahlian;
    }

    // Setter
    public void setNidn(String nidn) {
        this.nidn = nidn;
    }

    public void setBidangKeahlian(String bidangKeahlian) {
        this.bidangKeahlian = bidangKeahlian;
    }

    // Implementasi abstract method
    @Override
    public void tampilkanPeran() {
        System.out.println("Peran: Dosen");
    }
    
    @Override
    public int getBatasPinjaman() {
        return 5;
    }
}