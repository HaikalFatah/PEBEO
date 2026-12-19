
package Pertemuan_11;

import java.util.Scanner;

public abstract class LayananGame {

    protected String namaGame;
    protected String nickname;
    protected String idPemain;
    protected String namaPaket;
    protected int harga;
    protected int jumlah;

    public String getNamaGame() {
        return namaGame;
    }

    public String getNickname() {
        return nickname;
    }

    public String getIdPemain() {
        return idPemain;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public int getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    // Method abstract untuk polymorphism
    public abstract boolean pilihPaket(Scanner input);

    public int hitungTotal() {
        // Exception: ArithmeticException
        // Menangani hasil perkalian yang melebihi batas integer.
        return Math.multiplyExact(harga, jumlah);
    }

    public int hitungDiskon(int total) {
        if (total >= 100000) {
            return total * 10 / 100;
        } else if (total >= 50000) {
            return total * 5 / 100;
        }

        return 0;
    }
}
