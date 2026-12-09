/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author ACER
 */
public abstract class Pengguna {

    // Attribute
    private String idPengguna;
    private String nama;

    // Constructor
    public Pengguna(String idPengguna, String nama) {
        this.idPengguna = idPengguna;
        this.nama = nama;
    }

    // Getter
    public String getIdPengguna() {
        return idPengguna;
    }

    public String getNama() {
        return nama;
    }

    // Setter
    public void setIdPengguna(String idPengguna) {
        this.idPengguna = idPengguna;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // Abstract method
    public abstract void tampilkanPeran();
}