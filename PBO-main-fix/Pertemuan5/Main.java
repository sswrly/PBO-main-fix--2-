
package Pertemuan5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== PEMESANAN TREATMENT HEWAN ===");

        System.out.print("Nama Pemilik: ");
        String pemilik = input.nextLine();

        System.out.print("Nama Hewan: ");
        String hewan = input.nextLine();

        System.out.print("Jenis Hewan: ");
        String jenis = input.nextLine();

        System.out.print("Jenis Treatment: ");
        String treatment = input.nextLine();

        System.out.print("Harga: ");
        int harga = input.nextInt();

        Treatment data = new Treatment(
            pemilik, hewan, jenis, treatment, harga
        );

        data.tampilkanData();

        input.close();
    }
}
