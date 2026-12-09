/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;

/**
 *
 * @author ACER
 */
public class Buku {

    // Attribute
    private String kodeBuku;
    private String judul;
    private String penulis;
    private boolean tersedia;

    // Constructor
    public Buku(String kodeBuku, String judul,
                String penulis, boolean tersedia) {

        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.tersedia = tersedia;
    }

    // Getter
    public String getKodeBuku() {
        return kodeBuku;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    // Setter
    public void setKodeBuku(String kodeBuku) {
        this.kodeBuku = kodeBuku;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
}