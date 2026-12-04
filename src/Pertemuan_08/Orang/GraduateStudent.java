package Pertemuan_08.Orang;
// Subclass 3 (turunan Student)
// Person -> Student -> GraduateStudent = Multilevel
// Multilevel + Hierarchical = Hybrid Inheritance
public class GraduateStudent extends Student {

    GraduateStudent() {
        nama = "Citra";
        umur = 24;
    }

    void tampilkanGraduateStudent() {
        tampilkanData();
        System.out.println("Status : Graduate Student");
    }
}