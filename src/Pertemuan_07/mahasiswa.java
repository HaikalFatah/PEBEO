package Pertemuan_07;
import java.util.Scanner;

public class mahasiswa {

    private int nim, nilaiUTS, nilaiTugas, nilaiUAS;

    private String nama;

    public mahasiswa(int nim, int nilaiUTS, int nilaiTugas, int nilaiUAS, String nama){
        this.nim = nim;
        this.nilaiUTS = nilaiUTS;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUAS = nilaiUAS;
        this.nama = nama;

    }

    public void setnim(int nim){
        nim = nim;
        return;
    }

    public void setnilaiUTS(int nilaiUTS){
        nilaiUTS = nilaiUTS;
        return;
    }

    public void setnilaiTugas(int nilaiTugas){
        nilaiTugas = nilaiTugas;
        return;
    }

    public void setnama(String nama){
        nama = nama;
    }

    //get
    public int getnim(){
        return nim;
    }

    public int getnilaiUTS(){
        return nilaiUTS;
    }

    public int getnilaiTugas(){
        return nim;
    }

    public int getnilaiUAS(){
        return nim;
    }

    public String getnama(){
        return nama;
    }

    public static void main(String[] args){
        Scanner Menginput = new Scanner(System.in);


        System.out.println("===============================");
        System.out.println("((( MASUKKAN DATA MAHASISWA )))");
        System.out.println("===============================");
        System.out.print("Masukkan nama: " );
        String nama = Menginput.nextLine();

        System.out.print("Masukkan NIM: ");
        int nim = Menginput.nextInt();

        System.out.print("masukkan Nilai Tugas: ");
        int nilaiTugas = Menginput.nextInt();

        Menginput.close();






    }
}