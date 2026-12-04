package Pertemuan_08.Buah;

// Subclass 1 (turunan Fruits)
public class Citrus extends Fruits {

    Citrus() {
        nama = "Jeruk";
        warna = "Oranye";
    }

    void tampilkanCitrus() {
        tampilkanData();
        System.out.println("Jenis : Buah Citrus");
    }
}