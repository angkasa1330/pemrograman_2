/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author ACER
 */
public class RekeningGiro {
    extends Rekening{
    private double limitTarik;
    
    public RekeningTabungan (String noRek, String nama, double saldo, double limitTarik){

        this.limitTarik = limitTarik;
    }
    
    public double getLimitTarik (){
        return.limitTarik
    }
    
    public void setLimitTarik(){
        this.limitTarik=limitTarik;
    }
}