// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 6.1 - Soal 5

import java.util.Locale;
import java.util.Scanner;

public class RataRataNilai {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);

        double[] nilai = new double[5];
        double total = 0;

        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai tes ke-" + (i + 1) + " (0-100): ");
            nilai[i] = in.nextDouble();
            total += nilai[i];
        }

        double rata = total / nilai.length;
        System.out.printf(Locale.US, "Rata-rata mahasiswa: %.2f%n", rata);
        in.close();
    }
}
