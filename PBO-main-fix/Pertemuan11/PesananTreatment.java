package Pertemuan11;

// LEVEL 3
public class PesananTreatment extends TreatmentHewan {
    public PesananTreatment(String pemilik, String hewan, String jenis,
                            String treatment, int harga) {
        super(pemilik, hewan, jenis, treatment, harga);
    }

    public void tampilkanPesanan() {
        tampilkanData();
    }
}
