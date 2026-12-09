/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author ACER
 */
public class MainMethod{

    public static void main(String[] args) {
        RekeningTabungan tabungan = new RekeningTabungan(
        "001","Budi",1000000,2.5);

    tabungan.setor(500000);
    tabungan.tarik(200000);
    
    double bunga = tabungan.hitungBunga();
    
        System.out.println("=== Sistem Rekening Bank ===");
        System.out.println("Rekening Tabungan");
        System.out.println("No. Rekening : "+tabungan.nomorRekening);
        System.out.println("Nama Pemilik : "+tabungan.namaPemilik);
    System.out.println("Saldo akhir : Rp" +tabungan.getSaldo());
    System.out.println("Bunga (2.5%) : Rp" +bunga);
    
    RekeningGiro tabungan = new RekeningGiro(
        "002","Sari",2000000,5000000);
    
    double limitTarik=tabungan.getLimitTarik();
    
        System.out.println("Rekening Giro");
        System.out.println("No. Rekening : Rp"+tabungan.);
        System.out.println("nama Pemilik : Rp"+tabungan.namaPemilik);
        System.out.println("Saldo : Rp"+tabungan.saldo);
        System.out.println("Limit Tarik : Rp"+limitTarik);
    }
}
}
