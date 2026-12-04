package Pertemuan_07;
public class ReferenceVariables {
    // Method untuk menampilkan data mahasiswa
    static void tampilkanData(Mahasiswa mhs) {

        // Mengakses objek melalui variabel referensi
        System.out.println("Nama : " + mhs.nama);
        System.out.println("NIM  : " + mhs.nim);
    }

    public static void main(String[] args) {

        // Membuat objek baru di heap memory
        Mahasiswa mhs1 = new Mahasiswa();

        // Mengisi data objek
        mhs1.nama = "Fatah";
        mhs1.nim = "123456";

        // Memanggil method dengan parameter referensi objek
        tampilkanData(mhs1);

        // Mengakhiri program
        System.out.println("Program selesai");
    }
}

// Class untuk menyimpan data mahasiswa
class Mahasiswa {

    // Variabel instance yang menjadi bagian dari objek
    String nama;
    String nim;
}