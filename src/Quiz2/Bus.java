package Quiz2;

public class Bus extends Kendaraan {

    public Bus() {
        jenisKendaraan = "Bus";
    }

    @Override
    public int hitungBiaya(int jam) {
        return 10000 * jam;
    }
}