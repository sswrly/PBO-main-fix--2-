package Pertemuan11;

// Pesanan kucing tanpa biaya tambahan
public class PesananKucing extends PesananTreatment {
    public PesananKucing(String pemilik, String hewan, String jenis,
                         String treatment, int harga) {
        super(pemilik, hewan, jenis, treatment, harga);
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Catatan: Kucing, tanpa biaya tambahan");
    }
}
