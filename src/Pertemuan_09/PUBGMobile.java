package Pertemuan_09;
import java.util.Scanner;

// Subclass 3
public class PUBGMobile extends LayananGame {

    // Constructor
    public PUBGMobile() {
        namaGame = "PUBG Mobile";
    }

    // Memilih paket UC PUBG Mobile
    public boolean pilihPaket(Scanner input) {

        System.out.println("\n======= PAKET PUBG MOBILE =======");
        System.out.println("1. 60 UC  - Rp15.000");
        System.out.println("2. 325 UC - Rp75.000");
        System.out.println("3. 660 UC - Rp150.000");
        System.out.print("Pilih paket: ");

        int paket = input.nextInt();

        switch (paket) {
            case 1:
                setNamaPaket("60 UC");
                setHarga(15000);
                break;

            case 2:
                setNamaPaket("325 UC");
                setHarga(75000);
                break;

            case 3:
                setNamaPaket("660 UC");
                setHarga(150000);
                break;

            default:
                System.out.println("Paket tidak valid!");
                return false;
        }

        return true;
    }
}
