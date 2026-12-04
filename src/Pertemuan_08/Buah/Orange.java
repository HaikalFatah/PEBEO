package Pertemuan_08.Buah;

// Fruits -> Citrus -> Orange = Multilevel Inheritance
public class Orange extends Citrus {

    Orange() {
        nama = "Jeruk Mandarin";
        warna = "Oranye";
    }

    void tampilkanOrange() {
        tampilkanData();
        System.out.println("Jenis : Jeruk Mandarin");
    }
}