package Pertemuan_010;

public class Karnivora extends Hewan {

    public Karnivora(String namaHewan, String habitat,
                     int umur, double berat) {

        super(namaHewan, habitat, umur, berat, "Daging" );
    }

    @Override
    public void jenisMakanan() {

        System.out.println("Nama Hewan : " + getNamaHewan());
        System.out.println("Jenis      : Karnivora");
        System.out.println("Makanan    : " + getMakanan());
        System.out.println("Habitat    : " + getHabitat());
        System.out.println("Umur       : " + getUmur() + " tahun");
        System.out.println("Berat      : " + getBerat() + " kg");
    }
}