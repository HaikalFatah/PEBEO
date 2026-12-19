package Quiz2;

public class Motor extends Kendaraan {

    public Motor() {
        jenisKendaraan = "Motor";
    }

    @Override
    public int hitungBiaya(int jam) {
        return 2000 * jam;
    }
}