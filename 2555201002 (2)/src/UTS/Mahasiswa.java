
package UTS;

public class Mahasiswa extends Pengguna implements DapatMeminjam {

    // Attribute khusus mahasiswa
    private String nim;
    private String programStudi;

    // Constructor
    public Mahasiswa(String idPengguna, String nama,
                     String nim, String programStudi) {

        super(idPengguna, nama);

        this.nim = nim;
        this.programStudi = programStudi;
    }

    // Getter
    public String getNim() {
        return nim;
    }

    public String getProgramStudi() {
        return programStudi;
    }

    // Setter
    public void setNim(String nim) {
        this.nim = nim;
    }

    public void setProgramStudi(String programStudi) {
        this.programStudi = programStudi;
    }

    // Implementasi abstract method
    @Override
    public void tampilkanPeran() {
        System.out.println("Peran: Mahasiswa");
    }
    
    @Override
    public int getBatasPinjaman() {
        return 3;
    }
}