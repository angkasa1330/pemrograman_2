/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan6;

    //superclass
    abstract class RekeningAbs {
        protected String nama;
        protected double saldo;
        
        //konstruktor/constructor
        public RekeningAbs (String nama, double saldo){
            this.nama=nama;
            this.saldo=saldo;
        }
        
        public double getSaldo (){
            return saldo;
        }
        
        //method abstrak
        abstract double hitungBiayaAdmin ();
    }



