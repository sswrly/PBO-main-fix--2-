package Pertemuan10;

// Polymorphism: Anjing memiliki biaya tambahan
public class PesananAnjing extends PesananTreatment {
    private static final int BIAYA_TAMBAHAN = 10000;

    public PesananAnjing(String pemilik, String hewan, String jenis,
                         String treatment, int harga) {
        super(pemilik, hewan, jenis, treatment, harga);
    }

    @Override
    public int getHarga() {
        return super.getHarga() + BIAYA_TAMBAHAN;
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Catatan: Anjing, termasuk biaya tambahan Rp" + BIAYA_TAMBAHAN);
    }
}
