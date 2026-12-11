
package Pertemuan_07;
public class SimpleVariables {
    // Method untuk menghitung luas persegi
    static int hitungLuas(int sisi) {

        // Variabel lokal yang disimpan dalam call frame
        int luas = sisi * sisi;

        // Mengembalikan hasil perhitungan
        return luas;
    }

    public static void main(String[] args) {

        // Variabel lokal pada method main
        int sisi = 5;
        int hasil;

        // Memanggil method hitungLuas
        hasil = hitungLuas(sisi);

        // Menampilkan hasil perhitungan
        System.out.println("Sisi Persegi : " + sisi);
        System.out.println("Luas Persegi : " + hasil);
    }
}