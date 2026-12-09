/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan7;

/**
 *
 * @author ACER
 */

//polymorphism overriding
public class Kalkulator {
    int tambah (int a, int b){
        return a + b;
    }
    
    double tambah (double a, double b){
        return a + b;
    }
    
    public static void main(String[] args) {
        Kalkulator k = new Kalkulator ();
        System.out.println(k.tambah(6, 3));
    }
}
