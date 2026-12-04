package Pertemuan_010;

public class Herbivora extends Hewan {

    public Herbivora(String namaHewan, String habitat,
                     int umur, double berat) {

        super(namaHewan, habitat, umur, berat, "Tumbuhan");
    }

    @Override
    public void jenisMakanan() {

        System.out.println("Nama Hewan : " + getNamaHewan());
        System.out.println("Jenis      : Herbivora");
        System.out.println("Makanan    : " + getMakanan());
        System.out.println("Habitat    : " + getHabitat());
        System.out.println("Umur       : " + getUmur() + " tahun");
        System.out.println("Berat      : " + getBerat() + " kg");
    }
}