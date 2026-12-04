package Pertemuan_010;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       KLASIFIKASI HEWAN");
        System.out.println("================================");

        System.out.print("Masukkan jumlah data hewan: ");
        int jumlah = input.nextInt();
        input.nextLine();

        // Array untuk menyimpan objek hewan
        Hewan[] daftarHewan = new Hewan[jumlah];

        // Perulangan untuk memasukkan data
        for (int i = 0; i < jumlah; i++) {

            System.out.println("\nData Hewan ke-" + (i + 1));
            System.out.println("1. Karnivora");
            System.out.println("2. Herbivora");
            System.out.println("3. Omnivora");
            System.out.print("Pilih jenis hewan: ");

            int pilihan = input.nextInt();
            input.nextLine();

            // Memasukkan atribut hewan
            System.out.print("Nama hewan: ");
            String nama = input.nextLine();

            System.out.print("Habitat: ");
            String habitat = input.nextLine();

            System.out.print("Umur: ");
            int umur = input.nextInt();

            System.out.print("Berat (kg): ");
            double berat = input.nextDouble();
            input.nextLine();

            // Membuat objek berdasarkan pilihan
            switch (pilihan) {

                case 1:
                    daftarHewan[i] = new Karnivora(
                        nama, habitat, umur, berat
                    );
                    break;

                case 2:
                    daftarHewan[i] = new Herbivora(
                        nama, habitat, umur, berat
                    );
                    break;

                case 3:
                    daftarHewan[i] = new Omnivora(
                        nama, habitat, umur, berat
                    );
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
                    System.out.println("Silakan masukkan data kembali.");
                    i--;
                    break;
            }
        }

        // Menampilkan seluruh data hewan
        System.out.println("\n================================");
        System.out.println("       DAFTAR DATA HEWAN");
        System.out.println("================================");

        for (int i = 0; i < jumlah; i++) {

            System.out.println("\nData Hewan ke-" + (i + 1));
            System.out.println("--------------------------------");

            daftarHewan[i].jenisMakanan();
        }

        input.close();
    }
}