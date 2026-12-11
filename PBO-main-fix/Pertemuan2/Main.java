package Pertemuan2;

// Pertemuan 2: Data Type, Variable, Method and Expression
public class Main {

    // method dengan parameter dan return value
    static int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    static double hitungDiskon(int total, double persen) {
        return total * persen / 100;
    }

    public static void main(String[] args) {
        System.out.println("=== SISTEM TREATMENT HEWAN ===");

        // tipe data dan variabel
        String pemilik = "Alex";
        String hewan = "Jerry";
        char kodeJenis = 'K';            // K = Kucing, A = Anjing
        String treatment = "Potong Bulu";
        int harga = 50000;
        int jumlah = 2;
        boolean member = true;

        // ekspresi
        String jenis = (kodeJenis == 'K') ? "Kucing" : "Anjing";
        int total = hitungTotal(harga, jumlah);
        double diskon = member ? hitungDiskon(total, 10) : 0;
        double totalBayar = total - diskon;

        System.out.println("\n=== DETAIL PESANAN ===");
        System.out.println("Nama Pemilik: " + pemilik);
        System.out.println("Nama Hewan: " + hewan);
        System.out.println("Jenis Hewan: " + jenis);
        System.out.println("Treatment: " + treatment + " x" + jumlah);
        System.out.println("Total: Rp" + total);
        System.out.println("Diskon member 10%: Rp" + diskon);
        System.out.println("Total Biaya: Rp" + totalBayar);
    }
}
