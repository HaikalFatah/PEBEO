package Quiz2;

public class Mobil extends Kendaraan {

    public Mobil() {
        jenisKendaraan = "Mobil";
    }

    @Override
    public int hitungBiaya(int jam) {
        return 5000 * jam;
    }
}