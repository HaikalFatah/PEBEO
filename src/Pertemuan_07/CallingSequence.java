package Pertemuan_07;
public class CallingSequence {
    // Method ketiga
    static void method3() {
        System.out.println("Method 3 sedang dijalankan");
        System.out.println("Method 3 selesai");
    }

    // Method kedua
    static void method2() {
        System.out.println("Method 2 sedang dijalankan");

        // Memanggil method3
        method3();

        System.out.println("Kembali ke Method 2");
    }

    // Method utama
    public static void main(String[] args) {

        System.out.println("Program dimulai");

        // Memanggil method2
        method2();

        // Program kembali ke main setelah method2 selesai
        System.out.println("Kembali ke Main");
        System.out.println("Program selesai");
    }

}