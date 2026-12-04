package Pertemuan_08.Pekerja;

// Subclass 1
public class Manager extends Employee {

    Manager() {
        nama = "IYAS";
        gaji = 5000000;
    }

    void tampilkanManager() {
        tampilkanData();
        System.out.println("Jabatan : Manager");
    }
}