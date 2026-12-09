/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author ACER
 */
public class Rekening_Overriding extends Rekening {

    @Override
    public void tarik(double jumlah){
        saldo -= jumlah;
        System.out.println("Tarik : Rp" +jumlah);
  
        double biayaAdmin = 2500;
        saldo -= (jumlah + biayaAdmin);
        System.out.println("Tarik : Rp"+jumlah +"(Biaya admin: Rp"+biayaAdmin +")");
    }
}