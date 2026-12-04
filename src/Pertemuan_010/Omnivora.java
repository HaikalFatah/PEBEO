package Pertemuan_010;

public class Omnivora extends Hewan {

    public Omnivora(String namaHewan, String habitat,
                    int umur, double berat) {

        super(namaHewan, habitat, umur, berat,
              "Daging dan Tumbuhan");
    }

    @Override
    public void jenisMakanan() {

        System.out.println("Nama Hewan : " + getNamaHewan());
        System.out.println("Jenis      : Omnivora");
        System.out.println("Makanan    : " + getMakanan());
        System.out.println("Habitat    : " + getHabitat());
        System.out.println("Umur       : " + getUmur() + " tahun");
        System.out.println("Berat      : " + getBerat() + " kg");
    }
}