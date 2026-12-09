/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan4;

/**
 *
 * @author ACER
 */
import java.util.Scanner;

public class ATM {
    private Rekening rekening;

    public ATM(Rekening rekening) {
        this.rekening = rekening;
    }

    // Getter dan setter
    public Rekening getRekening() {
        return rekening;
    }

    public void setRekening(Rekening rekening) {
        if (rekening != null) {
            this.rekening = rekening;
        }
    }

    // Method ATM
    public void cekSaldo() {
        rekening.cekSaldo();
    }

    public void setorTunai(double jumlah) {
        rekening.setor(jumlah);
    }

    public void tarikTunai(double jumlah) {
        rekening.tarik(jumlah);
    }
}