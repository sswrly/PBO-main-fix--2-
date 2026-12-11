package Pertemuan3;

import java.util.Scanner;

// Pertemuan 3: Control Statement (do-while, switch-case, if-else)
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        // do-while: mengulang menu sampai pilih Keluar
        do {
            System.out.println("\n=== SISTEM TREATMENT HEWAN ===");
            System.out.println("1. Treatment Mandi");
            System.out.println("2. Potong Bulu");
            System.out.println("3. Potong Kuku");
            System.out.println("4. Pembersihan Telinga");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan >= 1 && pilihan <= 4) {
                String treatment = "";
                int harga = 0;

                // switch-case: pilih treatment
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

                // if-else: validasi jenis hewan
                if (!jenis.equalsIgnoreCase("Kucing") && !jenis.equalsIgnoreCase("Anjing")) {
                    System.out.println("Jenis hewan tidak tersedia!");
                    continue;
                }

                Treatment data = new Treatment();
                data.namaPemilik = pemilik;
                data.namaHewan = hewan;
                data.jenisHewan = jenis;
                data.jenisTreatment = treatment;
                data.harga = harga;

                System.out.println("\nPesanan berhasil!");
                data.tampilkanData();
            } else if (pilihan == 5) {
                System.out.println("Terima kasih telah menggunakan layanan kami!");
            } else {
                System.out.println("Pilihan menu tidak tersedia!");
            }
        } while (pilihan != 5);

        input.close();
    }
}
