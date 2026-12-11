package Pertemuan_06;

import java.util.Scanner;

public class project6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Membuat objek
        LayananGame topUp = new LayananGame();

        int pilihanGame, pilihanPaket, pilihanPembayaran;
        int harga, jumlah;
        String namaGame, namaPaket, nicknamePlayer;
        String idPlayer, metodePembayaran;

        // Menu game
        System.out.println("====================================");
        System.out.println("    <<< Sistem Top Up Game >>>");
        System.out.println("====================================");
        System.out.println("1. Mobile Legends");
        System.out.println("2. Free Fire");
        System.out.println("3. PUBG Mobile");
        System.out.println("====================================");
        System.out.print("Pilih game: ");
        pilihanGame = input.nextInt();

        // Menentukan game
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

        topUp.setNamaGame(namaGame);

        // Menu paket
        System.out.println("\n====================================");
        System.out.println("    <<< Pilih paket top up >>>");
        System.out.println("====================================");
        System.out.println("1. Paket kecil   Rp11.000");
        System.out.println("2. Paket sedang  Rp25.000");
        System.out.println("3. Paket besar   Rp50.000");
        System.out.println("====================================");
        System.out.print("Pilih paket: ");
        pilihanPaket = input.nextInt();

        // Menentukan paket dan harga
        switch (pilihanPaket) {
            case 1:
                namaPaket = "Paket kecil";
                harga = 11000;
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

        topUp.setNamaPaket(namaPaket);
        topUp.setHarga(harga);

        // Input nickname dan ID Player
        input.nextLine();
        System.out.print("Masukkan Nickname Player: ");
        nicknamePlayer = input.nextLine();
        System.out.print("Masukkan ID Player: ");
        idPlayer = input.nextLine();

        topUp.setIdPlayer(idPlayer);

        // Input jumlah paket
        System.out.print("Masukkan jumlah paket: ");
        jumlah = input.nextInt();

        if (jumlah <= 0) {
            System.out.println("Jumlah paket harus lebih dari 0!");
            input.close();
            return;
        }

        topUp.setJumlah(jumlah);

        // Menu metode pembayaran
        System.out.println("\n====================================");
        System.out.println("      <<< METODE PEMBAYARAN >>>");
        System.out.println("====================================");
        System.out.println("1. DANA");
        System.out.println("2. GoPay");
        System.out.println("3. Transfer Bank");
        System.out.println("====================================");
        System.out.print("Pilih metode pembayaran: ");
        pilihanPembayaran = input.nextInt();

        // Menentukan metode pembayaran
        switch (pilihanPembayaran) {
            case 1:
                metodePembayaran = "DANA";
                break;
            case 2:
                metodePembayaran = "GoPay";
                break;
            case 3:
                metodePembayaran = "Transfer Bank";
                break;
            default:
                System.out.println("Pilihan pembayaran tidak valid!");
                input.close();
                return;
        }

        // Menggunakan metode pembayaran langsung untuk transaksi ini

        // Menghitung total harga
        int totalHarga = topUp.hitungTotal(harga, jumlah);

        // Menghitung diskon
        double diskon = topUp.hitungDiskon(totalHarga);

        // Menghitung total bayar
        double totalBayar = totalHarga - diskon;

        // Menampilkan rincian transaksi
        System.out.println("\n====================================");
        System.out.println("      <<< RINCIAN TRANSAKSI >>>");
        System.out.println("====================================");
        System.out.println("Game        : " + topUp.getNamaGame());
        System.out.println("Nickname    : " + nicknamePlayer);
        System.out.println("ID Player   : " + topUp.getIdPlayer());
        System.out.println("Paket       : " + topUp.getNamaPaket());
        System.out.println("Jumlah      : " + topUp.getJumlah());
        System.out.println("Total harga : Rp" + totalHarga);
        System.out.println("Diskon      : Rp" + diskon);
        System.out.println("Total bayar : Rp" + totalBayar);
        System.out.println("Pembayaran  : " + metodePembayaran);
        System.out.println("====================================");

        input.close();
    }
}