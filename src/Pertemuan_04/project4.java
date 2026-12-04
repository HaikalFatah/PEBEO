// pertemuan 2 Tipe Data
// Pertemuan 3 Control Statements
// pertemuan 4 Functions and Parameters

package Pertemuan_04;
import java.util.Scanner;

public class project4 {

    // Fungsi untuk menghitung total harga
    static int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihanGame, pilihanPaket, harga, jumlah;
        String namaGame, namaPaket;

        System.out.println("====================================");
        System.out.println("     <<< Sistem Top Up Game >>>");
        System.out.println("====================================");
        System.out.println("1. Mobile Legends");
        System.out.println("2. Free Fire");
        System.out.println("3. PUBG Mobile");
        System.out.println("====================================");
        System.out.print("Pilih game: ");
        pilihanGame = input.nextInt();

        // Menentukan game yang dipilih
        switch (pilihanGame) {
            case 1:
                namaGame = "Mobile Legends";
                break;
            case 2:
                namaGame = "Free Fire";
                break;
            case 3:
                namaGame = "PUBG Mobile";
                break;
            default:
                System.out.println("Pilihan game tidak valid!");
                input.close();
                return;
        }

        System.out.println("\n====================================");
        System.out.println("      <<< Pilih paket top up >>>");
        System.out.println("====================================");
        System.out.println("1. Paket kecil   Rp10.000");
        System.out.println("2. Paket sedang  Rp25.000");
        System.out.println("3. Paket besar   Rp50.000");
        System.out.println("====================================");
        System.out.print("Pilih paket: ");
        pilihanPaket = input.nextInt();

        // Menentukan paket dan harga
        switch (pilihanPaket) {
            case 1:
                namaPaket = "Paket kecil";
                harga = 10000;
                break;
            case 2:
                namaPaket = "Paket sedang";
                harga = 25000;
                break;
            case 3:
                namaPaket = "Paket besar";
                harga = 50000;
                break;
            default:
                System.out.println("Pilihan paket tidak valid!");
                input.close();
                return;
        }

        System.out.print("Masukkan jumlah paket: ");
        jumlah = input.nextInt();

        // Mengecek jumlah paket
        if (jumlah <= 0) {
            System.out.println("Jumlah paket harus lebih dari 0!");
        } else {
            int totalHarga = hitungTotal(harga, jumlah);
            System.out.println("\n====================================");
            System.out.println("<<< RINCIAN TRANSAKSI >>>");
            System.out.println("====================================");
            System.out.println("Game        : " + namaGame);
            System.out.println("Paket       : " + namaPaket);
            System.out.println("Jumlah      : " + jumlah);
            System.out.println("Total harga : Rp" + totalHarga);
            System.out.println("====================================");
        }

        input.close();
    }
}