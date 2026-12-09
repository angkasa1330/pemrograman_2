/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author ACER
 */
public class Rekening {
    protected String nomorRekening;
    protected String namaPemilik;
    protected double saldo;
    
    public void setor (double jumlah){
        saldo += jumlah;
    }
    
    public void tarik (double jumlah){
        if (jumlah <= saldo){
            saldo -= jumlah;
        }else{
            System.out.println("Saldo tidak mencukupi");
        }
    }
    
    public double getSaldo(){
        return saldo;
    }
}
