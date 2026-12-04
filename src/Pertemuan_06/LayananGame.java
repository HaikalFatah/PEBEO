package Pertemuan_06;
class LayananGame {
    // Encapsulation
    String namaGame;
    String nicknamePlayer;
    String idPlayer;
    private String namaPaket;
    private String metodePembayaran;
    private int harga;
    private int jumlah;

    // Constructor
    public LayananGame() {
        namaGame = "";
        nicknamePlayer = "";
        idPlayer = "";
        namaPaket = "";
        metodePembayaran = "";
        harga = 0;
        jumlah = 0;
    }

    // Setter
    public void setNamaGame(String namaGame) {
        this.namaGame = namaGame;
    }

    public void setNicknamePlayer(String nicknamePlayer) {
        this.nicknamePlayer = nicknamePlayer;
    }

    public void setIdPlayer(String idPlayer) {
        this.idPlayer = idPlayer;
    }

    public void setNamaPaket(String namaPaket) {
        this.namaPaket = namaPaket;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    // Getter
    public String getNamaGame() {
        return namaGame;
    }

    public String getNicknamePlayer() {
        return nicknamePlayer;
    }

    public String getIdPlayer() {
        return idPlayer;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public int getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    // Fungsi menghitung total harga
    public int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    // Fungsi menghitung diskon
    public double hitungDiskon(int totalHarga) {
        if (totalHarga >= 100000) {
            return totalHarga * 0.10;
        } else if (totalHarga >= 50000) {
            return totalHarga * 0.05;
        } else {
            return 0;
        }
    }
}