package Pertemuan6;

// Pertemuan 6: Implementasi Encapsulation dalam studi kasus
public class Pesanan {
    private Hewan hewan;
    private Treatment treatment;

    public Pesanan(Hewan hewan, Treatment treatment) {
        this.hewan = hewan;
        this.treatment = treatment;
    }

    public int getTotal() {
        return treatment.getHarga();
    }
    public void tampilkanData() {
        System.out.println("\n=== DETAIL PESANAN ===");
        System.out.println("Nama Pemilik: " + hewan.getPemilik().getNama());
        System.out.println("Nama Hewan: " + hewan.getNama());
        System.out.println("Jenis Hewan: " + hewan.getJenis());
        System.out.println("Treatment: " + treatment.getNamaTreatment());
        System.out.println("Total Biaya: Rp" + getTotal());
    }
}
