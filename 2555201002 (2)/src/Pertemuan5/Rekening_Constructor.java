/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author ACER
 */
public class Rekening_Constructor {
    protected String nomorRekening;
    protected String namaPemilik;
    protected double saldo;
    
    public Rekening_Constructor(String noRek, String nama, double saldo){
        this.nomorRekening = noRek;
        this.namaPemilik = nama;
        this.saldo = saldo;
    }
}

