package Pertemuan9;

// Pertemuan 9: Inheritance Details (superclass, protected, super)
public class Treatment {
    private String namaPemilik, namaHewan, jenisHewan, jenisTreatment;
    private int harga;

    public Treatment(String pemilik, String hewan, String jenis,
                     String treatment, int harga) {
        this.namaPemilik = pemilik;
        this.namaHewan = hewan;
        this.jenisHewan = jenis;
        this.jenisTreatment = treatment;
        this.harga = harga;
    }

    public String getNamaPemilik() { return namaPemilik; }
    public String getNamaHewan() { return namaHewan; }
    public String getJenisTreatment() { return jenisTreatment; }
    public int getHarga() { return harga; }

    // protected: hanya bisa diakses class turunan / package yang sama
    protected String getJenisHewan() { return jenisHewan; }

    public void tampilkanData() {
        System.out.println("\n=== DETAIL PESANAN ===");
        System.out.println("Nama Pemilik: " + getNamaPemilik());
        System.out.println("Nama Hewan: " + getNamaHewan());
        System.out.println("Jenis Hewan: " + getJenisHewan());
        System.out.println("Treatment: " + getJenisTreatment());
        System.out.println("Total Biaya: Rp" + getHarga());
    }
}
