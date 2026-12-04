package Pertemuan_09;
import java.util.Scanner;

// Subclass 2
public class FreeFire extends LayananGame {

    // Constructor
    public FreeFire() {
        namaGame = "Free Fire";
    }

    // Memilih paket Diamond Free Fire
    public boolean pilihPaket(Scanner input) {

        System.out.println("\n======= PAKET FREE FIRE =======");
        System.out.println("1. 70 Diamond  - Rp10.000");//alhalfeh
        System.out.println("2. 140 Diamond - Rp20.000");
        System.out.println("3. 355 Diamond - Rp50.000");
        System.out.print("Pilih paket: ");

        int paket = input.nextInt();

        switch (paket) {
            case 1:
                setNamaPaket("70 Diamond");
                setHarga(10000); 
                break;

            case 2:
                setNamaPaket("140 Diamond");
                setHarga(20000);
                break;

            case 3:
                setNamaPaket("355 Diamond");
                setHarga(50000);
                break;

            default:
                System.out.println("Paket tidak valid!");
                return false;
        }

        return true;
    }
}
