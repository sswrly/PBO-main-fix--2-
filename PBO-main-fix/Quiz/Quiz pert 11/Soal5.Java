
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan angka pertama: ");
                int a = sc.nextInt();

                System.out.print("Masukkan angka kedua: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException | ArithmeticException e) {

                if (e instanceof InputMismatchException) {
                    System.out.println("Input harus berupa angka!");
                    sc.nextLine();

                } else {
                    System.out.println("Tidak bisa membagi dengan nol!");
                }

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
