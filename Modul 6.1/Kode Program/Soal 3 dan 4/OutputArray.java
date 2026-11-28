// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 6.1 - Soal 3 dan 4

// Pembuktian jawaban soal 3 dan 4 (jawaban teori ada di dokumen Word).
public class OutputArray {

    public static void main(String[] args) {
        // Soal 3
        int num[] = {7, 7, 6, 6, 5, 5, 4, 4};
        System.out.print("Output soal 3: ");
        for (int i = 0; i < 8; i = i + 2)
            System.out.print(num[i]);
        System.out.println();

        // Soal 4
        int[][] num2 = {{3, 3, 3}, {2, 2, 2}};
        int[] array = {4, 3, 2};
        for (int i = 0; i < 3; i++) {
            num2[1][i] = num2[0][i] + array[i];
        }
        System.out.println("Output soal 4:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(num2[i][j]);
            }
            System.out.println();
        }
    }
}
