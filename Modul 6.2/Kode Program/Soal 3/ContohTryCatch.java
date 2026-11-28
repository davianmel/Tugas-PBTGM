// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 6.2 - Soal 3

import java.util.InputMismatchException;
import java.util.Scanner;

// Contoh exception yang sering terjadi: InputMismatchException
// (pengguna mengetik huruf padahal program meminta angka) dan
// ArrayIndexOutOfBoundsException. Keduanya ditangani dengan try/catch.
public class ContohTryCatch {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // 1) InputMismatchException
        try {
            System.out.print("Masukkan sebuah bilangan bulat: ");
            int angka = in.nextInt();
            System.out.println("Anda memasukkan: " + angka);
        } catch (InputMismatchException e) {
            System.out.println("Input salah! Yang dimasukkan harus berupa bilangan bulat.");
        } finally {
            System.out.println("Blok finally selalu dijalankan.");
        }

        // 2) ArrayIndexOutOfBoundsException
        int[] data = {10, 20, 30};
        try {
            System.out.println("data[5] = " + data[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Indeks di luar batas array: " + e.getMessage());
        }

        System.out.println("Program tetap berjalan sampai selesai.");
        in.close();
    }
}
