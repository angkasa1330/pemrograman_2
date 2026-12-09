/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan3;

/**
 *
 * @author ACER
 */
import java.util.Scanner;

public class ATM {

    Rekening rekening;

    public ATM(Rekening rekening) {
        this.rekening = rekening;
    }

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
    