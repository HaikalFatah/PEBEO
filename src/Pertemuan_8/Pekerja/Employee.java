package Pekerja;

// Superclass
public class Employee {
    String nama;
    int gaji;

    void tampilkanData() {
        System.out.println("Nama : " + nama);
        System.out.println("Gaji : Rp" + gaji);
    }
}