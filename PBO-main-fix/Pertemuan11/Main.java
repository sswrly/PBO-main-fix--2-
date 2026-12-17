package Pertemuan11;

import java.util.Scanner;
import java.util.ArrayList;

// Pertemuan 11: Exception Handling
public class Main {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Treatment> riwayat = new ArrayList<>();

    public static void tampilkanMenu() {
        System.out.println("\n=== SISTEM TREATMENT HEWAN ===");
        System.out.println("1. Treatment Mandi");
        System.out.println("2. Potong Bulu");
        System.out.println("3. Potong Kuku");
        System.out.println("4. Pembersihan Telinga");
        System.out.println("5. Keluar");
        System.out.print("Pilih menu: ");
    }

    // Exception Handling untuk input menu yang bukan angka
    public static int bacaPilihan() {
        while (true) {
            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Input harus berupa angka! Coba lagi: ");
            }
        }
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

        Treatment data;
        if (jenis.equalsIgnoreCase("Kucing")) {
            data = new PesananKucing(pemilik, hewan, jenis, treatment, harga);
        } else {
            data = new PesananAnjing(pemilik, hewan, jenis, treatment, harga);
        }

        riwayat.add(data);
        System.out.println("\nPesanan berhasil!");
        data.tampilkanData();
    }

    public static void main(String[] args) {
        int pilihan;

        do {
            tampilkanMenu();
            pilihan = bacaPilihan();

            if (pilihan >= 1 && pilihan <= 4) {
                pesanTreatment(pilihan);
            } else if (pilihan == 5) {
                System.out.println("Terima kasih telah menggunakan layanan kami!");
            } else {
                System.out.println("Pilihan menu tidak tersedia!");
            }
        } while (pilihan != 5);

        int totalSemua = 0;
        for (Treatment t : riwayat) {
            totalSemua += t.getHarga();
        }

        System.out.println("\nJumlah pesanan: " + riwayat.size());
        System.out.println("Total pendapatan: Rp" + totalSemua);
        input.close();
    }
}
