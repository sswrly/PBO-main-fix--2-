package Pertemuan3;

// Pertemuan 3: Control Statement (Treatment dipakai oleh menu di Main)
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
