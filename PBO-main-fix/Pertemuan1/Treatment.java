package Pertemuan1;

// Pertemuan 1: Introduction to OOP (class = blueprint, object = hasil cetakan)
public class Treatment {
    // atribut
    String namaPemilik;
    String namaHewan;
    String jenisHewan;
    String jenisTreatment;
    int harga;

    // method
    void tampilkanData() {
        System.out.println("\n=== DETAIL PESANAN ===");
        System.out.println("Nama Pemilik: " + namaPemilik);
        System.out.println("Nama Hewan: " + namaHewan);
        System.out.println("Jenis Hewan: " + jenisHewan);
        System.out.println("Treatment: " + jenisTreatment);
        System.out.println("Total Biaya: Rp" + harga);
    }
}
