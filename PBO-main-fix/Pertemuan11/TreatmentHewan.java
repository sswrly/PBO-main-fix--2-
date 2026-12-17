package Pertemuan11;

// LEVEL 2
public class TreatmentHewan extends Treatment {
    private String statusPesanan;

    public TreatmentHewan(String pemilik, String hewan, String jenis,
                          String treatment, int harga) {
        super(pemilik, hewan, jenis, treatment, harga);
        statusPesanan = "Pesanan berhasil";
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Status: " + statusPesanan);
    }
}
