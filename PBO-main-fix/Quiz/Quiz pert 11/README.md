SOAL 1
public class Soal1 {
    public static void main(String[] args) {

        int[] angka = {10, 20, 30};

        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");

        } finally {
            System.out.println("D");
        }

        System.out.println("E");
    }
}

Output Program:
A
C
D
E

Jawaban:Dari hasil percobaan ini, huruf B tidak muncul karena program mengalami error saat mengambil data array. Jadi, program langsung menjalankan bagian catch, kemudian finally, dan dilanjutkan ke perintah berikutnya.

SOAL 2
No.	Kode	                                                    Jawaban Exception
1	int hasil = 15 / 0; 	                                    ArithmeticException
2	String nama = null; System.out.println(nama.length());	    NullPointerException
3	Integer.parseInt("sepuluh");	                            NumberFormatException
4	int[] data = {1, 2}; System.out.println(data[5]);	        ArrayIndexOutOfBoundsException

SOAL 3
Terdapat dua masalah dalam code tersebut:
catch (Exception e) {
    System.out.println("Terjadi error lain.");
} catch (InputMismatchException e) {
    System.out.println("Harus berupa angka!");
}

Perbaikan Code:
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
                break;
            }
        }

        sc.close();
    }
}

Penyebab Kedua Kesalahan:

-Kesalahan pertama terjadi karena urutan catch terbalik. Exception ditulis lebih dahulu daripada InputMismatchException, sehingga Java menganggap error sudah ditangani dan menyebabkan program gagal di-compile.

-Kesalahan kedua terjadi karena input yang salah, seperti huruf abc, tidak dibersihkan dari Scanner. Akibatnya, program bisa membaca input yang sama berulang kali dan menyebabkan error. Untuk memperbaikinya, ditambahkan sc.nextLine() agar input yang salah dibersihkan.

SOAL 4

public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {

        try {
            tarikSaldo(50000, 100000);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

-Harusnya disini terjadi eror karena penarikan saldo melebihi batas maka akan muncul: Saldo tidak mencukupi

SOAL 5
Jawaban:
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

Contoh output ketika berhasil:
Masukkan angka pertama: 20
Masukkan angka kedua: 5
Hasil pembagian: 4
--- Proses pengecekan selesai ---


Contoh output ketika pembagi 0:
Masukkan angka pertama: 20
Masukkan angka kedua: 0
Tidak bisa membagi dengan nol!
--- Proses pengecekan selesai ---
Masukkan angka pertama:
