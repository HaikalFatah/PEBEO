package Pertemuan_05;
import java.util.Scanner;

public class testing {

    static int hitungtotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihanGame, pilihanPaket, jumlah, harga;
        String namaGame, namaPaket, idPlayer, nicknamePlayer;

        System.out.println("\n====================================");
        System.out.println("<<< Sistem Top Up Game >>>");
        System.out.println("====================================");
        System.out.println("1. Free Fire");
        System.out.println("2. Mobile Legends");
        System.out.println("3. PUBG Mobile");
        System.out.println("====================================");
        System.out.print("Masukkan pilihan: ");
        pilihanGame = input.nextInt();
        input.nextLine();

        switch (pilihanGame) {
            case 1:
                namaGame = "Free Fire";
                break;
            case 2:
                namaGame = "Mobile Legends";
                break;
            case 3:
                namaGame = "PUBG Mobile";
                break;
            default:
                System.out.println("pilihan tidak valid");
                input.close();
                return;
        }

        System.out.print("\nMasukkan ID Player: ");
        idPlayer = input.nextLine();

        System.out.print("Masukkan Nickname Player: ");
        nicknamePlayer = input.nextLine();

        System.out.println("\n====================================");
        System.out.println("<<< Pilih Paket Top up >>>");
        System.out.println("====================================");
        System.out.println("1. 50 diamond");
        System.out.println("2. 100 diamond");
        System.out.println("3. 200 diamond");
        System.out.println("====================================");
        System.out.print("Masukkan pilihan: ");
        pilihanPaket = input.nextInt();

        switch (pilihanPaket) {
            case 1:
                namaPaket = "50 diamond";
                harga = 10000;
                break;
            case 2:
                namaPaket = "100 diamond";
                harga = 25000;
                break;
            case 3:
                namaPaket = "200 diamond";
                harga = 50000;
                break;
            default:
                System.out.println("pilihan tidak valid");
                input.close();
                return;
        }

        System.out.print("\nMasukkan Jumlah Paket: ");
        jumlah = input.nextInt();

        if (jumlah <= 0) {
            System.out.println("jumlah paket harus lebih dari nol!");
        } else {
            int totalharga = hitungtotal(harga, jumlah);
            System.out.println("\n====================================");
            System.out.println("<<< Rincian Transaksi >>>");
            System.out.println("====================================");
            System.out.println("ID Player   : " + idPlayer);
            System.out.println("Nickname    : " + nicknamePlayer);
            System.out.println("Game        : " + namaGame);
            System.out.println("Paket       : " + namaPaket);
            System.out.println("Jumlah      : " + jumlah);
            System.out.println("Total harga : Rp" + totalharga);
            System.out.println("====================================");
        }

        input.close();
    }
}