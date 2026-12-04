package Pertemuan_07;
import java.util.Scanner;

public class Buku{
    static void tampilkanInfo(String judul, String penulis, String tahunTerbit)
    {
        System.out.println("==============================");
        System.out.println("(((((((((( DATA BUKU ))))))))))");
        System.out.println("==============================");
        System.out.println("Judul Buku      : " + judul);
        System.out.println("Penulis         : " + penulis);
        System.out.println("Tahun Terbit    : " + tahunTerbit);
        System.out.println("==============================");
    }



    public static void main(String [] args){
        Scanner inputan = new Scanner(System.in);

        int input;
        String judul, penulis, tahunTerbit;

        System.out.println("==============================");
        System.out.println("((( MASUKKAN INFORMASI BUKU )))");
        System.out.println("==============================");
        System.out.print("Masukkan Jumlah Data buku: ");
        input = inputan.nextInt();

        inputan.nextLine();

        System.out.println();

        for(int i=0; i<input; i++)
        {


            System.out.println("Masukkan data buku ke-" + (i+1));
            System.out.println("==============================");
            System.out.print("Masukkan Judul Buku   : ");
            judul = inputan.nextLine();

            System.out.print("Masukkan Nama Penulis : ");
            penulis = inputan.nextLine();

            System.out.print("Masukkan Tahun Terbit : ");
            tahunTerbit = inputan.nextLine();

            System.out.println("==============================");

            tampilkanInfo(judul, penulis, tahunTerbit);



        }

        inputan.close();



    }
}