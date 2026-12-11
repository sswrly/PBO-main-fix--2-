package Pertemuan5;

// Pertemuan 5: Encapsulation (Concept)
public class Treatment {
    // atribut private: hanya bisa diakses lewat getter/setter
    private String namaPemilik;
    private String namaHewan;
    private String jenisHewan;
    private String jenisTreatment;
    private int harga;

    public Treatment(String pemilik, String hewan, String jenis, String treatment, int harga) {
        this.namaPemilik = pemilik;
        this.namaHewan = hewan;
        this.jenisHewan = jenis;
        this.jenisTreatment = treatment;
        setHarga(harga);
    }

    public String getNamaPemilik() { return namaPemilik; }
    public String getNamaHewan() { return namaHewan; }
    public String getJenisHewan() { return jenisHewan; }
    public String getJenisTreatment() { return jenisTreatment; }
    public int getHarga() { return harga; }

    // setter dengan validasi
    public void setHarga(int harga) {
        if (harga > 0) {
            this.harga = harga;
        } else {
            System.out.println("Harga harus lebih dari 0!");
        }
    }

    public void tampilkanData() {
        System.out.println("\n=== DETAIL PESANAN ===");
        System.out.println("Nama Pemilik: " + getNamaPemilik());
        System.out.println("Nama Hewan: " + getNamaHewan());
        System.out.println("Jenis Hewan: " + getJenisHewan());
        System.out.println("Treatment: " + getJenisTreatment());
        System.out.println("Total Biaya: Rp" + getHarga());
    }
}
