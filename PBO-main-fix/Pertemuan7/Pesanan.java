package Pertemuan7;

// Pertemuan 7: Memory Management (static, final, heap, garbage collector)
public class Pesanan {
    // static: satu variabel dipakai bersama semua object
    private static int jumlahPesanan = 0;

    private final int id; // final: tidak bisa diubah lagi

    private Hewan hewan;
    private Treatment treatment;

    public Pesanan(Hewan hewan, Treatment treatment) {
        jumlahPesanan++;
        this.id = jumlahPesanan;
        this.hewan = hewan;
        this.treatment = treatment;
    }

    public int getTotal() {
        return treatment.getHarga();
    }

    public static int getJumlahPesanan() {
        return jumlahPesanan;
    }

    public void tampilkanData() {
        System.out.println("\n=== DETAIL PESANAN ===");
        System.out.println("ID Pesanan: " + id);
        System.out.println("Nama Pemilik: " + hewan.getPemilik().getNama());
        System.out.println("Nama Hewan: " + hewan.getNama());
        System.out.println("Jenis Hewan: " + hewan.getJenis());
        System.out.println("Treatment: " + treatment.getNamaTreatment());
        System.out.println("Total Biaya: Rp" + getTotal());
    }
}
