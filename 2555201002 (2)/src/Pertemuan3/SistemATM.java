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

public class SistemATM {
    
public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Nasabah nasabah = new Nasabah(
            "Budi",
            "Blitar",
            "123456789"
        );

        Rekening rekening = new Rekening(
            "0012345678",
            nasabah.nama,
            500000
        );

        ATM atm = new ATM(rekening);

        int pilihan;
        double jumlah;

        System.out.println("=== SISTEM ATM ===");
        System.out.println("Nama Nasabah : " + nasabah.nama);
        System.out.println("Alamat       : " + nasabah.alamat);
        System.out.println("No Identitas : " + nasabah.noIdentitas);
        System.out.println("No Rekening  : " + rekening.nomorRekening);

        do {
            System.out.println("\n=== MENU ATM ===");
            System.out.println("1. Cek Saldo");
            System.out.println("2. Setor Tunai");
            System.out.println("3. Tarik Tunai");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    atm.cekSaldo();
                    break;

                case 2:
                    System.out.print("Masukkan jumlah setor: Rp");
                    jumlah = input.nextDouble();
                    atm.setorTunai(jumlah);
                    break;

                case 3:
                    System.out.print("Masukkan jumlah penarikan: Rp");
                    jumlah = input.nextDouble();
                    atm.tarikTunai(jumlah);
                    break;

                case 4:
                    System.out.println("Terima kasih telah menggunakan ATM.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 4);

        input.close();
    }
}