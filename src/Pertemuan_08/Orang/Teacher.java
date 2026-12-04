package Pertemuan_08.Orang;

// Subclass 2 (turunan Person)
public class Teacher extends Person {

    Teacher() {
        nama = "Budi";
        umur = 40;
    }

    void tampilkanTeacher() {
        tampilkanData();
        System.out.println("Status : Teacher");
    }
}