package Pertemuan_08.Orang;

// Subclass 1 (turunan Person)
// Student dan Teacher sama-sama turunan Person = Hierarchical
public class Student extends Person {

    Student() {
        nama = "Andi";
        umur = 20;
    }

    void tampilkanStudent() {
        tampilkanData();
        System.out.println("Status : Student");
    }
}