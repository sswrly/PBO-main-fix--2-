package Pertemuan7;

import java.util.Scanner;

// Pertemuan 7: Memory Management
public class Main {

    static Scanner input = new Scanner(System.in);
    // reference di stack, object-nya di heap
    static Pesanan terakhir;

    public static void tampilkanMenu() {
        System.out.println("\n=== SISTEM TREATMENT HEWAN ===");
        System.out.println("1. Treatment Mandi");
        System.out.println("2. Potong Bulu");
        System.out.println("3. Potong Kuku");
        System.out.println("4. Pembersihan Telinga");
        System.out.println("5. Keluar");
        System.out.print("Pilih menu: ");
    }

    public static void pesanTreatment(int pilihan) {
        String treatment = "";
        int harga = 0;

        switch (pilihan) {
            case 1:
                treatment = "Mandi";
                harga = 35000;
                break;
            case 2:
                treatment = "Potong Bulu";
                harga = 50000;
                break;
            case 3:
                treatment = "Potong Kuku";
                harga = 15000;
                break;
            case 4:
                treatment = "Pembersihan Telinga";
                harga = 20000;
                break;
        }

        System.out.print("Nama pemilik: ");
        String pemilik = input.nextLine();
        System.out.print("Nama hewan: ");
        String hewan = input.nextLine();
        System.out.print("Jenis hewan (Kucing/Anjing): ");
        String jenis = input.nextLine();

        if (!jenis.equalsIgnoreCase("Kucing")
                && !jenis.equalsIgnoreCase("Anjing")) {
            System.out.println("Jenis hewan tidak tersedia!");
            return;
        }


        Pemilik pemilikObj = new Pemilik(pemilik);
        Hewan hewanObj = new Hewan(hewan, jenis, pemilikObj);
        Treatment treatmentObj = new Treatment(treatment, harga);
        Pesanan data = new Pesanan(hewanObj, treatmentObj);
        terakhir = data; // dua reference menunjuk object yang sama

        System.out.println("\nPesanan berhasil!");
        data.tampilkanData();
    }

    public static void main(String[] args) {
        int pilihan;

        do {
            tampilkanMenu();
            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan >= 1 && pilihan <= 4) {
                pesanTreatment(pilihan);
            } else if (pilihan == 5) {
                System.out.println("Terima kasih telah menggunakan layanan kami!");
            } else {
                System.out.println("Pilihan menu tidak tersedia!");
            }
        } while (pilihan != 5);

        System.out.println("Total pesanan dibuat: " + Pesanan.getJumlahPesanan());

        // hapus reference -> object jadi kandidat garbage collector
        terakhir = null;
        System.gc();
        Runtime runtime = Runtime.getRuntime();
        long terpakai = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Memori terpakai: " + terpakai / 1024 + " KB");
        input.close();
    }
}
