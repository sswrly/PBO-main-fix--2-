package Pertemuan8;

// subclass: mewarisi Treatment
public class TreatmentHewan extends Treatment {
    private String statusPesanan;

    public TreatmentHewan(String pemilik, String hewan, String jenis,
                          String treatment, int harga) {
        super(pemilik, hewan, jenis, treatment, harga); // constructor superclass
        statusPesanan = "Pesanan berhasil";
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Status: " + statusPesanan);
    }
}
