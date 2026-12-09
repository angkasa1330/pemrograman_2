/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan4;

/**
 *
 * @author ACER
 */
public class Nasabah {
    private String nama;
    private String alamat;
    private String noIdentitas;

    public Nasabah(String nama, String alamat, String noIdentitas) {
        this.nama = nama;
        this.alamat = alamat;
        this.noIdentitas = noIdentitas;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getNoIdentitas() {
        return noIdentitas;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void setNoIdentitas(String noIdentitas) {
        this.noIdentitas = noIdentitas;
    }
}