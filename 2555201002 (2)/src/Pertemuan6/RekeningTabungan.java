/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan6;

class RekeningTabungan extends RekeningAbs{
    public RekeningTabungan (String nama, double saldo){
        super (nama, saldo);
    }
    
    @Override
    double hitungBiayaAdmin(){
        return 5000;
    }
}