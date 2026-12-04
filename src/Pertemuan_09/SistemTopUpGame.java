package Pertemuan_09;
import java.util.Scanner;

// Pertemuan 2 - Tipe Data
// Pertemuan 3 - Control Statements
// Pertemuan 4 - Functions and Parameters
// Pertemuan 5 - Encapsulation
// Pertemuan 7 - Memory Management
// Pertemuan 8 - Inheritance

public class SistemTopUpGame {

    public static void main(String[] args) {

        // Scanner untuk menerima input dari pengguna
        Scanner input = new Scanner(System.in);

        // Variabel untuk mengulang transaksi
        int ulang = 1; 

        do {

            // Variabel referensi untuk menyimpan objek game
            LayananGame topUp;

            // Menampilkan menu pilihan game
            System.out.println("\n==================================");
            System.out.println("        SISTEM TOP UP GAME");
            System.out.println("==================================");
            System.out.println("1. Mobile Legends");
            System.out.println("2. Free Fire");
            System.out.println("3. PUBG Mobile");
            System.out.println("4. Tidak jadi beli");
            System.out.print("Pilih game: ");

            int game = input.nextInt();

            // Memilih objek berdasarkan jenis game
            // Menggunakan Hierarchical Inheritance
            switch (game) {
                case 1:
                    topUp = new MobileLegends();
                    break;

                case 2:
                    topUp = new FreeFire();
                    break;

                case 3:
                    topUp = new PUBGMobile();
                    break;

                case 4:
                    System.out.println("\nAnda membatalkan pembelian.");
                    ulang = 2;
                    continue;

                default:
                    System.out.println("Pilihan tidak valid!");
                    continue;
            }

            // Memilih paket sesuai dengan game yang dipilih
            boolean paketValid = false;

            switch (game) {
                case 1:
                    MobileLegends ml = (MobileLegends) topUp;
                    paketValid = ml.pilihPaket(input);
                    break;

                case 2:
                    FreeFire ff = (FreeFire) topUp;
                    paketValid = ff.pilihPaket(input);
                    break;

                case 3:
                    PUBGMobile pubg = (PUBGMobile) topUp;
                    paketValid = pubg.pilihPaket(input);
                    break;
            }

            // Jika paket tidak valid, kembali ke menu awal
            if (!paketValid) {
                continue;
            }

            // Input nickname dan ID Player
            input.nextLine();

            System.out.print("\nNickname Player: ");
            topUp.setNickname(input.nextLine());

            System.out.print("ID Player: ");
            topUp.setIdPlayer(input.nextLine());

            // Input jumlah paket
            System.out.print("Jumlah paket: ");
            int jumlah = input.nextInt();

            // Memastikan jumlah paket lebih dari 0
            if (jumlah <= 0) {
                System.out.println("Jumlah harus lebih dari 0!");
                continue;
            }

            topUp.setJumlah(jumlah);

            // Menampilkan menu metode pembayaran
            System.out.println("\n======= METODE PEMBAYARAN ======="); //bikin inheritance lagi
            System.out.println("1. DANA");
            System.out.println("2. GoPay");
            System.out.println("3. Transfer Bank");
            System.out.print("Pilih pembayaran: ");

            int bayar = input.nextInt();

            // Menentukan metode pembayaran
            switch (bayar) {
                case 1:
                    topUp.setPembayaran("DANA");
                    break;

                case 2:
                    topUp.setPembayaran("GoPay");
                    break;

                case 3:
                    topUp.setPembayaran("Transfer Bank");
                    break;

                default:
                    System.out.println("Pembayaran tidak valid!");
                    continue;
            }

            // Menghitung total harga
            int total = topUp.hitungTotal();

            // Menghitung diskon
            double diskon = topUp.hitungDiskon(total);

            // Menghitung total setelah diskon
            double totalBayar = total - diskon;

            // Input uang pembayaran
            System.out.println("\n==================================");
            System.out.println("          PEMBAYARAN");
            System.out.println("==================================");
            System.out.println("Total yang harus dibayar: Rp" + (int) totalBayar);
            System.out.print("Masukkan uang pembayaran: Rp");

            int uang = input.nextInt();

            // Mengecek apakah uang pembayaran mencukupi
            // Jika kurang, pengguna diminta memasukkan uang kembali
            while (uang < totalBayar) {
                System.out.println("Uang pembayaran tidak cukup!\n");
                System.out.println("Silakan masukkan uang kembali.");

                System.out.print("Masukkan uang pembayaran: Rp");
                uang = input.nextInt();
            }

            // Menyimpan uang pembayaran
            topUp.setUangBayar(uang);

            // Menghitung uang kembalian
            topUp.hitungKembalian(totalBayar);

            // Menampilkan struk pembayaran
            System.out.println("\n==================================");
            System.out.println("       STRUK PEMBAYARAN GAME");
            System.out.println("==================================");
            System.out.println("Game           : " + topUp.getNamaGame());
            System.out.println("Nickname       : " + topUp.getNickname());
            System.out.println("ID Player      : " + topUp.getIdPlayer());
            System.out.println("----------------------------------");
            System.out.println("Paket          : " + topUp.getNamaPaket());
            System.out.println("Harga          : Rp" + topUp.getHarga());
            System.out.println("Jumlah         : " + topUp.getJumlah());
            System.out.println("----------------------------------");
            System.out.println("Total Harga    : Rp" + total);
            System.out.println("Diskon         : Rp" + (int) diskon);
            System.out.println("Total Bayar    : Rp" + (int) totalBayar);
            System.out.println("----------------------------------");
            System.out.println("Uang Pembayaran: Rp" + topUp.getUangBayar());
            System.out.println("Kembalian      : Rp" + topUp.getKembalian());
            System.out.println("Pembayaran     : " + topUp.getPembayaran());
            System.out.println("----------------------------------");

            // Pertemuan 7 - Memory Management
            // Memanggil method untuk memproses transaksi
            topUp.prosesTransaksi();

            System.out.println("==================================");
            System.out.println("\nBelanja lagi?");
            System.out.println("1. Ya");
            System.out.println("2. Tidak");
            System.out.print("Pilih: ");

            ulang = input.nextInt();

        } while (ulang == 1);

        System.out.println("\nTerima kasih sudah berbelanja!");

        input.close();
    }
}
