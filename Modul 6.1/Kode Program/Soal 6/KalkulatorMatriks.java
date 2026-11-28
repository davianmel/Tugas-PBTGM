// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 6.1 - Soal 6

import java.util.Locale;
import java.util.Scanner;

public class KalkulatorMatriks {

    static Scanner in = new Scanner(System.in);

    // Membaca sebuah matriks dari pengguna
    static double[][] inputMatriks(String nama) {
        System.out.print("Jumlah baris matriks " + nama + ": ");
        int baris = in.nextInt();
        System.out.print("Jumlah kolom matriks " + nama + ": ");
        int kolom = in.nextInt();
        double[][] m = new double[baris][kolom];
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(nama + "[" + (i + 1) + "][" + (j + 1) + "] = ");
                m[i][j] = in.nextDouble();
            }
        }
        return m;
    }

    static double[][] tambah(double[][] a, double[][] b) {
        double[][] h = new double[a.length][a[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++)
                h[i][j] = a[i][j] + b[i][j];
        return h;
    }

    static double[][] kurang(double[][] a, double[][] b) {
        double[][] h = new double[a.length][a[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++)
                h[i][j] = a[i][j] - b[i][j];
        return h;
    }

    // Baris matriks pertama x kolom matriks kedua
    static double[][] kali(double[][] a, double[][] b) {
        double[][] h = new double[a.length][b[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < b[0].length; j++)
                for (int k = 0; k < b.length; k++)
                    h[i][j] += a[i][k] * b[k][j];
        return h;
    }

    // Angka bulat ditampilkan tanpa ",0"
    static String fmt(double v) {
        if (v == Math.rint(v)) return String.valueOf((long) v);
        return String.format(Locale.US, "%.2f", v);
    }

    static void tampil(double[][] m) {
        for (int i = 0; i < m.length; i++) {
            System.out.print("[ ");
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(fmt(m[i][j]) + " ");
            }
            System.out.println("]");
        }
    }

    static void tampilMenu() {
        System.out.println("\n===== MENU MATRIKS =====");
        System.out.println("a. Masukkan Matriks A");
        System.out.println("b. Masukkan Matriks B");
        System.out.println("c. Tampilkan A + B");
        System.out.println("d. Tampilkan A - B");
        System.out.println("e. Tampilkan A * B");
        System.out.println("f. Keluar");
        System.out.print("Pilihan: ");
    }

    public static void main(String[] args) {
        in.useLocale(Locale.US);
        double[][] A = null;
        double[][] B = null;
        boolean jalan = true;

        while (jalan) {
            tampilMenu();
            if (!in.hasNext()) break;
            char pilih = Character.toLowerCase(in.next().charAt(0));

            switch (pilih) {
                case 'a':
                    A = inputMatriks("A");
                    break;
                case 'b':
                    B = inputMatriks("B");
                    break;
                case 'c':
                case 'd':
                    if (A == null || B == null) {
                        System.out.println("Isi Matriks A dan B terlebih dahulu.");
                    } else if (A.length != B.length || A[0].length != B[0].length) {
                        System.out.println("Ukuran A dan B harus sama untuk penjumlahan/pengurangan.");
                    } else if (pilih == 'c') {
                        System.out.println("Hasil A + B:");
                        tampil(tambah(A, B));
                    } else {
                        System.out.println("Hasil A - B:");
                        tampil(kurang(A, B));
                    }
                    break;
                case 'e':
                    if (A == null || B == null) {
                        System.out.println("Isi Matriks A dan B terlebih dahulu.");
                    } else if (A[0].length != B.length) {
                        System.out.println("Jumlah kolom A harus sama dengan jumlah baris B.");
                    } else {
                        System.out.println("Hasil A * B:");
                        tampil(kali(A, B));
                    }
                    break;
                case 'f':
                    System.out.println("Terima kasih. Program selesai.");
                    jalan = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        in.close();
    }
}
