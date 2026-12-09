/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan2;

/**
 *
 * @author ACER
 */
import java.util.Scanner;

public class AtmProsedural {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int pinBenar = 1234;
        int pin;
        int percobaan = 0;
        double saldo = 1000000;
        int pilihan;

        while (percobaan < 3) {
            System.out.print("Masukkan PIN: ");
            pin = input.nextInt();

            if (pin == pinBenar) {
                System.out.println("PIN benar. Selamat datang!");
                break;
            } else {
                percobaan++;
                System.out.println("PIN salah!");

                if (percobaan == 3) {
                    System.out.println("Anda telah salah memasukkan PIN sebanyak 3 kali.");
                    System.out.println("Program selesai.");
                    input.close();
                    return;
                }

                System.out.println("Sisa percobaan: " + (3 - percobaan));
            }
        }
        
        do {
            System.out.println("\n===== MENU ATM =====");
            System.out.println("1. Cek Saldo");
            System.out.println("2. Tarik Saldo");
            System.out.println("3. Setor Saldo");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("Saldo Anda: Rp" + saldo);
                    break;

                case 2:
                    System.out.print("Masukkan jumlah yang ingin ditarik: Rp");
                    double tarik = input.nextDouble();

                    if (tarik <= 0) {
                        System.out.println("Jumlah penarikan tidak valid.");
                    } else if (tarik > saldo) {
                        System.out.println("Saldo tidak mencukupi.");
                    } else {
                        saldo -= tarik;
                        System.out.println("Penarikan berhasil.");
                        System.out.println("Saldo Anda sekarang: Rp" + saldo);
                    }
                    break;

                case 3:
                    System.out.print("Masukkan jumlah yang ingin disetor: Rp");
                    double setor = input.nextDouble();

                    if (setor <= 0) {
                        System.out.println("Jumlah setoran tidak valid.");
                    } else {
                        saldo += setor;
                        System.out.println("Setoran berhasil.");
                        System.out.println("Saldo Anda sekarang: Rp" + saldo);
                    }
                    break;

                case 4:
                    System.out.println("Terima kasih telah menggunakan ATM.");
                    break;

                default:
                    System.out.println("Pilihan menu tidak tersedia.");
            }

        } while (pilihan != 4);

        input.close();
    }
}