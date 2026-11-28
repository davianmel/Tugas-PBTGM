// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 5.2 - Soal 4

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

    // Hapus spasi dan tanda baca, ubah ke huruf kecil, lalu urutkan hurufnya
    static char[] normalisasi(String teks) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < teks.length(); i++) {
            char c = teks.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                sb.append(Character.toLowerCase(c));
            }
        }
        char[] hasil = sb.toString().toCharArray();
        Arrays.sort(hasil);
        return hasil;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan string pertama : ");
        String s1 = in.nextLine();
        System.out.print("Masukkan string kedua   : ");
        String s2 = in.nextLine();

        if (Arrays.equals(normalisasi(s1), normalisasi(s2))) {
            System.out.println("\"" + s1 + "\" adalah anagram dari \"" + s2 + "\"");
        } else {
            System.out.println("\"" + s1 + "\" BUKAN anagram dari \"" + s2 + "\"");
        }
        in.close();
    }
}
