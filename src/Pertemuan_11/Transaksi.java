
package Pertemuan_11;

public class Transaksi {

    private String detail;
    private int totalBayar;
    private int uangBayar;
    private int kembalian;

    public Transaksi(
        String detail,
        int totalBayar,
        int uangBayar,
        int kembalian
    ) {
        this.detail = detail;
        this.totalBayar = totalBayar;
        this.uangBayar = uangBayar;
        this.kembalian = kembalian;
    }

    public void tampilkanTransaksi(int nomor) {
        System.out.println("\n========================================");
        System.out.println("          DETAIL TRANSAKSI KE-" + nomor);
        System.out.println("========================================");

        System.out.println(detail);

        System.out.println("----------------------------------------");
        System.out.println("Total Pembayaran : Rp" + totalBayar);
        System.out.println("Uang Dibayarkan  : Rp" + uangBayar);
        System.out.println("Kembalian        : Rp" + kembalian);
        System.out.println("----------------------------------------");
        System.out.println("Status           : BERHASIL");
        System.out.println("========================================");
    }
}
