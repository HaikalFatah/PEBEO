
package Pertemuan_11;

import java.util.Scanner;
import java.util.InputMismatchException;

public class SistemTopUpGame {

    // METHOD INPUT ANGKA
    public static int inputAngka(Scanner input, String pesan) {
        while (true) {
            try {
                System.out.print(pesan);
                int angka = input.nextInt();
                input.nextLine();

                return angka;

            } catch (InputMismatchException e) {
                // Exception: InputMismatchException
                // Menangani input yang bukan berupa angka.
                System.out.println(
                    "Input harus berupa angka! Silakan coba lagi."
                );

                // Membersihkan input yang salah.
                input.nextLine();
            }
        }
    }

    // METHOD VALIDASI PILIHAN
    public static int inputPilihan(
        Scanner input,
        String pesan,
        int minimal,
        int maksimal
    ) {
        while (true) {
            int pilihan = inputAngka(input, pesan);

            if (pilihan >= minimal && pilihan <= maksimal) {
                return pilihan;
            }

            System.out.println(
                "Pilihan harus antara " + minimal +
                " sampai " + maksimal + "!"
            );
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Transaksi[] riwayat = new Transaksi[100];
        int jumlahTransaksi = 0;

        int menu = 0;

        do {
            try {
                System.out.println("\n========================================");
                System.out.println("           SISTEM TOP UP GAME");
                System.out.println("========================================");
                System.out.println("1. Top Up Game");
                System.out.println("2. Lihat Semua Transaksi");
                System.out.println("3. Selesai");
                System.out.println("----------------------------------------");

                menu = inputPilihan(input, "Pilih menu: ", 1, 3);

                switch (menu) {

                    case 1: {

                        if (jumlahTransaksi >= riwayat.length) {
                            System.out.println(
                                "Penyimpanan transaksi penuh!"
                            );
                            break;
                        }

                        System.out.println("\n========== PILIH GAME ==========");
                        System.out.println("1. Mobile Legends");
                        System.out.println("2. Free Fire");
                        System.out.println("3. PUBG Mobile");

                        int pilihanGame = inputPilihan(
                            input, "Pilih game: ", 1, 3
                        );

                        LayananGame topUp = null;

                        switch (pilihanGame) {
                            case 1:
                                topUp = new MobileLegends();
                                break;

                            case 2:
                                topUp = new FreeFire();
                                break;

                            case 3:
                                topUp = new PUBGMobile();
                                break;
                        }

                        // POLYMORPHISM PEMILIHAN PAKET
                        topUp.pilihPaket(input);

                        System.out.print("Masukkan nickname: ");
                        topUp.nickname = input.nextLine();

                        System.out.print("Masukkan ID pemain: ");
                        topUp.idPemain = input.nextLine();

                        // VALIDASI JUMLAH PEMBELIAN
                        while (true) {
                            try {
                                topUp.jumlah = inputAngka(
                                    input,
                                    "Masukkan jumlah pembelian: "
                                );

                                // Exception: IllegalArgumentException
                                // Menolak jumlah pembelian nol atau negatif.
                                if (topUp.jumlah <= 0) {
                                    throw new IllegalArgumentException(
                                        "Jumlah harus lebih dari 0!"
                                    );
                                }

                                break;

                            } catch (IllegalArgumentException e) {
                                System.out.println(
                                    "Error: " + e.getMessage()
                                );
                            }
                        }

                        // PERHITUNGAN TOTAL DAN DISKON
                        int total = topUp.hitungTotal();
                        int diskon = topUp.hitungDiskon(total);
                        int totalBayar = total - diskon;

                        System.out.println("\n========================================");
                        System.out.println("           RINCIAN PEMBELIAN");
                        System.out.println("========================================");
                        System.out.println(
                            "Game           : " + topUp.getNamaGame()
                        );
                        System.out.println(
                            "Nickname       : " + topUp.getNickname()
                        );
                        System.out.println(
                            "ID Pemain      : " + topUp.getIdPemain()
                        );
                        System.out.println(
                            "Paket          : " + topUp.getNamaPaket()
                        );
                        System.out.println(
                            "Harga          : Rp" + topUp.getHarga()
                        );
                        System.out.println(
                            "Jumlah         : " + topUp.getJumlah()
                        );
                        System.out.println("----------------------------------------");
                        System.out.println("Total          : Rp" + total);
                        System.out.println("Diskon         : Rp" + diskon);
                        System.out.println(
                            "Total Bayar    : Rp" + totalBayar
                        );
                        System.out.println("========================================");

                        // METODE PEMBAYARAN
                        System.out.println("\n======= METODE PEMBAYARAN =======");
                        System.out.println("1. DANA");
                        System.out.println("2. GoPay");
                        System.out.println("3. Transfer Bank");

                        int pilihanBayar = inputPilihan(
                            input, "Pilih pembayaran: ", 1, 3
                        );

                        String metodePembayaran = "";

                        switch (pilihanBayar) {
                            case 1:
                                metodePembayaran = "DANA";
                                break;

                            case 2:
                                metodePembayaran = "GoPay";
                                break;

                            case 3:
                                metodePembayaran = "Transfer Bank";
                                break;
                        }

                        // INPUT NOMINAL PEMBAYARAN
                        int uangBayar;

                        while (true) {
                            uangBayar = inputAngka(
                                input,
                                "Masukkan nominal pembayaran: Rp"
                            );

                            // Validasi nominal pembayaran
                            if (uangBayar < totalBayar) {
                                System.out.println(
                                    "Uang tidak mencukupi!"
                                );

                                System.out.println(
                                    "Kekurangan: Rp" +
                                    (totalBayar - uangBayar)
                                );
                            } else {
                                break;
                            }
                        }

                        int kembalian = uangBayar - totalBayar;

                        System.out.println("\n========================================");
                        System.out.println("          PEMBAYARAN BERHASIL");
                        System.out.println("========================================");
                        System.out.println(
                            "Metode Bayar   : " + metodePembayaran
                        );
                        System.out.println(
                            "Total Bayar    : Rp" + totalBayar
                        );
                        System.out.println(
                            "Uang Dibayar   : Rp" + uangBayar
                        );
                        System.out.println(
                            "Kembalian      : Rp" + kembalian
                        );
                        System.out.println("========================================");

                        // MENYIMPAN CATATAN TRANSAKSI
                        String detail =
                            "Game           : " + topUp.getNamaGame() +
                            "\nNickname       : " + topUp.getNickname() +
                            "\nID Pemain      : " + topUp.getIdPemain() +
                            "\nPaket          : " + topUp.getNamaPaket() +
                            "\nHarga          : Rp" + topUp.getHarga() +
                            "\nJumlah         : " + topUp.getJumlah() +
                            "\nMetode Bayar   : " + metodePembayaran +
                            "\nDiskon         : Rp" + diskon;

                        riwayat[jumlahTransaksi] = new Transaksi(
                            detail,
                            totalBayar,
                            uangBayar,
                            kembalian
                        );

                        jumlahTransaksi++;

                        System.out.println(
                            "Transaksi berhasil disimpan!"
                        );

                        break;
                    }

                    case 2:
                        tampilkanSemuaTransaksi(
                            riwayat,
                            jumlahTransaksi
                        );
                        break;

                    case 3:
                        System.out.println("\nProgram selesai.");

                        tampilkanSemuaTransaksi(
                            riwayat,
                            jumlahTransaksi
                        );

                        System.out.println(
                            "\nTerima kasih sudah berbelanja!"
                        );
                        break;
                }

            } catch (ArithmeticException e) {
                // Exception: ArithmeticException
                // Menangani hasil perhitungan yang melebihi batas integer.
                System.out.println(
                    "\nError: Hasil perhitungan terlalu besar!"
                );
            }

        } while (menu != 3);

        input.close();
    }

    // METHOD MENAMPILKAN SEMUA TRANSAKSI
    public static void tampilkanSemuaTransaksi(
        Transaksi[] riwayat,
        int jumlahTransaksi
    ) {

        System.out.println("\n========================================");
        System.out.println("            RIWAYAT TRANSAKSI");
        System.out.println("========================================");

        if (jumlahTransaksi == 0) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        for (int i = 0; i < jumlahTransaksi; i++) {
            riwayat[i].tampilkanTransaksi(i + 1);
        }

        System.out.println(
            "\nTotal transaksi berhasil: " + jumlahTransaksi
        );
    }
}
