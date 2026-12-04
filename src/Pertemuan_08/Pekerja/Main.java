package Pertemuan_08.Pekerja;

public class Main {
    public static void main(String[] args) {

        Manager m = new Manager();
        Progammer p = new Progammer();

        System.out.println("====================");
        System.out.println("    DATA MANAGER    ");
        System.out.println("====================");
        m.tampilkanManager();

        System.out.println("=========================");
        System.out.println("\n    DATA PROGRAMMER    ");
        System.out.println("=========================");
        p.tampilkanProgrammer();
    }
}