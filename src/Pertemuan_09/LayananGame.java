package Pertemuan_09;
// Superclass (Class Induk)
public class LayananGame {

    protected String namaGame;

    private String nickname, idPlayer, namaPaket, pembayaran;
    private int harga, jumlah;
    private int uangBayar, kembalian;

    // Constructor
    public LayananGame() {
        namaGame = "";
        nickname = "";
        idPlayer = "";
        namaPaket = "";
        pembayaran = "";
        harga = 0;
        jumlah = 0;
        uangBayar = 0;
        kembalian = 0;
    }

    // Setter
    public void setNamaGame(String nama) {
        namaGame = nama;
    }

    public void setNickname(String nama) {
        nickname = nama;
    }

    public void setIdPlayer(String id) {
        idPlayer = id;
    }

    public void setNamaPaket(String paket) {
        namaPaket = paket;
    }

    public void setPembayaran(String metode) {
        pembayaran = metode;
    }

    public void setHarga(int h) {
        harga = h;
    }

    public void setJumlah(int j) {
        jumlah = j;
    }

    public void setUangBayar(int uang) {
        uangBayar = uang;
    }

    // Getter
    public String getNamaGame() {
        return namaGame;
    }

    public String getNickname() {
        return nickname;
    }

    public String getIdPlayer() {
        return idPlayer;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public String getPembayaran() {
        return pembayaran;
    }

    public int getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getUangBayar() {
        return uangBayar;
    }

    public int getKembalian() {
        return kembalian;
    }

    // Menghitung total harga
    protected int hitungTotal() {
        return harga * jumlah;
    }

    // Menghitung diskon
    public double hitungDiskon(int total) {
        if (total >= 100000) {
            return total * 0.10;
        } else if (total >= 50000) {
            return total * 0.05;
        } else {
            return 0;
        }
    }

    // Menghitung kembalian
    public void hitungKembalian(double totalBayar) {
        kembalian = (int) (uangBayar - totalBayar);
    }

    // Pertemuan 7 - Memory Management
    public void prosesTransaksi() {
        System.out.println("\nTransaksi sedang diproses...");
        tampilkanStatus();
    }

    public void tampilkanStatus() {
        System.out.println("Status: Transaksi berhasil!");
    }
}
