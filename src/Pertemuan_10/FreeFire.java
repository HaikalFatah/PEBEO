
package Pertemuan_10;

import java.util.Scanner;

public class FreeFire extends LayananGame {

    public FreeFire() {
        namaGame = "Free Fire";
    }

    @Override
    public boolean pilihPaket(Scanner input) {
        System.out.println("\n======= PAKET FREE FIRE =======");
        System.out.println("1. 70 Diamonds  - Rp10.000");
        System.out.println("2. 140 Diamonds - Rp20.000");
        System.out.println("3. 355 Diamonds - Rp50.000");
        System.out.println("4. 720 Diamonds - Rp100.000");
        System.out.print("Pilih paket: ");

        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                namaPaket = "70 Diamonds";
                harga = 10000;
                break;
            case 2:
                namaPaket = "140 Diamonds";
                harga = 20000;
                break;
            case 3:
                namaPaket = "355 Diamonds";
                harga = 50000;
                break;
            case 4:
                namaPaket = "720 Diamonds";
                harga = 100000;
                break;
            default:
                System.out.println("Pilihan tidak valid!");
                return false;
        }

        return true;
    }
}
