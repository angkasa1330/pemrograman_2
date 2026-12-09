/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author ACER
 */
public class RekeningTabungan
    extends Rekening{
    private double bunga;
    
    public RekeningTabungan (String noRek, String nama, double saldo, double bunga){

        this.bunga = bunga;
    }
    
    public double hitungBunga(){
        return getSaldo() * (bunga/100);
    }
    
    public void setBunga(){
        this.bunga = bunga;
    }
    
    public double getBunga(){
        return bunga;
    }
}

