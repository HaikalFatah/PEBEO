package Pertemuan_08.Orang;

public class Main {
    public static void main(String[] args) {

        Student s = new Student();
        Teacher t = new Teacher();
        GraduateStudent g = new GraduateStudent();

        System.out.println("=== DATA STUDENT ===");
        s.tampilkanStudent();

        System.out.println("\n=== DATA TEACHER ===");
        t.tampilkanTeacher();

        System.out.println("\n=== DATA GRADUATE STUDENT ===");
        g.tampilkanGraduateStudent();
    }
}