
package Pertemuan_11;

import java.util.Scanner;

public class MobileLegends extends LayananGame {

    public MobileLegends() {
        namaGame = "Mobile Legends";
    }

    @Override
    public boolean pilihPaket(Scanner input) {
        System.out.println("\n======= PAKET MOBILE LEGENDS =======");
        System.out.println("1. 86 Diamonds  - Rp20.000");
        System.out.println("2. 172 Diamonds - Rp40.000");
        System.out.println("3. 257 Diamonds - Rp60.000");
        System.out.println("4. 344 Diamonds - Rp80.000");
        System.out.print("Pilih paket: ");

        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                namaPaket = "86 Diamonds";
                harga = 20000;
                break;
            case 2:
                namaPaket = "172 Diamonds";
                harga = 40000;
                break;
            case 3:
                namaPaket = "257 Diamonds";
                harga = 60000;
                break;
            case 4:
                namaPaket = "344 Diamonds";
                harga = 80000;
                break;
            default:
                System.out.println("Pilihan tidak valid!");
                return false;
        }

        return true;
    }
}
