package Pertemuan_010;

public class Hewan {

    // Atribut private
    private String namaHewan;
    private String habitat;
    private int umur;
    private double berat;

    // Atribut protected
    protected String makanan;

    // Constructor
    public Hewan(String namaHewan, String habitat,
                 int umur, double berat, String makanan) {

        this.namaHewan = namaHewan;
        this.habitat = habitat;
        this.umur = umur;
        this.berat = berat;
        this.makanan = makanan;
    }

    // Setter dan Getter
    public void setNamaHewan(String namaHewan) {
        this.namaHewan = namaHewan;
    }

    public String getNamaHewan() {
        return namaHewan;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public int getUmur() {
        return umur;
    }

    public void setBerat(double berat) {
        this.berat = berat;
    }

    public double getBerat() {
        return berat;
    }

    public void setMakanan(String makanan) {
        this.makanan = makanan;
    }

    public String getMakanan() {
        return makanan;
    }

    // Method yang akan dioverride
    public void jenisMakanan() {
        System.out.println("Jenis makanan: " + makanan);
    }
}