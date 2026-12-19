
package Quiz1;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Hewan hewan;

        while (true) {
            try {
                System.out.println("\n=========================");
                System.out.println("   PROGRAM SUARA HEWAN");
                System.out.println("=========================");
                System.out.println("1. Kucing");
                System.out.println("2. Anjing");
                System.out.println("=========================");
                System.out.print("Masukkan pilihan : ");

                int pilihan = input.nextInt();

                if (pilihan == 1) {
                    hewan = new Kucing();
                    System.out.println("Hewan yang dipilih : Kucing");

                } else if (pilihan == 2) {
                    hewan = new Anjing();
                    System.out.println("Hewan yang dipilih : Anjing");

                } else {
                    System.out.println("Pilihan hewan tidak tersedia.");
                    continue;
                }

                System.out.print("Suara hewan : ");
                hewan.suara();

                break;

            } catch (InputMismatchException e) {
                System.out.println("Terjadi kesalahan!");
                System.out.println("Input harus berupa angka.");
                input.nextLine();

            }
        }

        input.close();
    }
}
