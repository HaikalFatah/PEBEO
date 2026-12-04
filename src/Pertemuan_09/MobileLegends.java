package Pertemuan_09;
import java.util.Scanner;

// Subclass 1
public class MobileLegends extends LayananGame {

    // Constructor
    public MobileLegends() {
        namaGame = "Mobile Legends";
    }

    // Memilih paket Diamond Mobile Legends
    public boolean pilihPaket(Scanner input) {

        System.out.println("\n===== PAKET MOBILE LEGENDS =====");
        System.out.println("1. 86 Diamond  - Rp20.000");
        System.out.println("2. 172 Diamond - Rp40.000");
        System.out.println("3. 257 Diamond - Rp60.000");
        System.out.print("Pilih paket: ");

        int paket = input.nextInt();

        switch (paket) {
            case 1:
                setNamaPaket("86 Diamond");
                setHarga(20000);
                break;

            case 2:
                setNamaPaket("172 Diamond");
                setHarga(40000);
                break;

            case 3:
                setNamaPaket("257 Diamond");
                setHarga(60000);
                break;

            default:
                System.out.println("Paket tidak valid!");
                return false;
        }

        return true;
    }
}
