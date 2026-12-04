package Pertemuan_08.Pekerja;

// Subclass 2
public class Progammer extends Employee {

    Progammer() {
        nama = "RIFKI";
        gaji = 4000000;
    }

    void tampilkanProgrammer() {
        tampilkanData();
        System.out.println("Jabatan : Programmer");
    }
}