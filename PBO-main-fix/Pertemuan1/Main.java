package Pertemuan1;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEM TREATMENT HEWAN ===");

        // dua object dari satu class
        Treatment pesanan1 = new Treatment();
        pesanan1.namaPemilik = "Alex";
        pesanan1.namaHewan = "Jerry";
        pesanan1.jenisHewan = "Kucing";
        pesanan1.jenisTreatment = "Potong Bulu";
        pesanan1.harga = 50000;

        Treatment pesanan2 = new Treatment();
        pesanan2.namaPemilik = "Budi";
        pesanan2.namaHewan = "Bruno";
        pesanan2.jenisHewan = "Anjing";
        pesanan2.jenisTreatment = "Mandi";
        pesanan2.harga = 35000;

        pesanan1.tampilkanData();
        pesanan2.tampilkanData();
    }
}
