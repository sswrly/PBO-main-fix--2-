package Pertemuan9;

import java.util.Scanner;

// Pertemuan 9: Inheritance Details (3 level)
public class Main {

    static Scanner input = new Scanner(System.in);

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


        // objek dari kelas tingkat ketiga
        PesananTreatment data = new PesananTreatment(pemilik, hewan, jenis, treatment, harga);

        System.out.println("\nPesanan berhasil!");
        data.tampilkanPesanan();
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

        input.close();
    }
}
