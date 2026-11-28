// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 6.1 - Soal 1 dan 2

import java.util.Arrays;

public class DeklarasiArray {

    public static void main(String[] args) {
        // Contoh di awal soal
        int[] score = new int[9];          // array 1 dimensi, 9 nilai int
        float[][] price = new float[10][3]; // array 2 dimensi, 10 baris 3 kolom

        // Soal 1: matrix long 4 baris x 3 kolom, semua nilai 5
        long[][] matrix = {
            {5, 5, 5},
            {5, 5, 5},
            {5, 5, 5},
            {5, 5, 5}
        };

        // Soal 2: array byte berukuran 10, semua entri bernilai 1
        byte[] values = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1};

        System.out.println("score  : " + Arrays.toString(score));
        System.out.println("price  : " + price.length + " baris x " + price[0].length + " kolom");
        System.out.println("matrix :");
        for (int i = 0; i < matrix.length; i++) {
            System.out.println("  " + Arrays.toString(matrix[i]));
        }
        System.out.println("values : " + Arrays.toString(values));
    }
}
