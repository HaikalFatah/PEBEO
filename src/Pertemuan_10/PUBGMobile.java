
package Pertemuan_10;

import java.util.Scanner;

public class PUBGMobile extends LayananGame {

    public PUBGMobile() {
        namaGame = "PUBG Mobile";
    }

    @Override
    public boolean pilihPaket(Scanner input) {
        System.out.println("\n======= PAKET PUBG MOBILE =======");
        System.out.println("1. 60 UC    - Rp15.000");
        System.out.println("2. 325 UC   - Rp75.000");
        System.out.println("3. 660 UC   - Rp150.000");
        System.out.println("4. 1800 UC  - Rp400.000");
        System.out.print("Pilih paket: ");

        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                namaPaket = "60 UC";
                harga = 15000;
                break;
            case 2:
                namaPaket = "325 UC";
                harga = 75000;
                break;
            case 3:
                namaPaket = "660 UC";
                harga = 150000;
                break;
            case 4:
                namaPaket = "1800 UC";
                harga = 400000;
                break;
            default:
                System.out.println("Pilihan tidak valid!");
                return false;
        }

        return true;
    }
}
