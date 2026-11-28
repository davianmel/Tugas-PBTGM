// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 5.1 - Soal 7

import java.util.Locale;
import java.util.Scanner;

public class HitungCat {

    // Ember 5 liter: $15, menutup 1500 kaki persegi
    // Ember 1 liter: $4,  menutup 300 kaki persegi
    static final int COVER_5L = 1500;
    static final int COVER_1L = 300;
    static final int HARGA_5L = 15;
    static final int HARGA_1L = 4;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);

        System.out.print("Tinggi ruangan (kaki)  : ");
        double tinggi = in.nextDouble();
        System.out.print("Panjang ruangan (kaki) : ");
        double panjang = in.nextDouble();
        System.out.print("Lebar ruangan (kaki)   : ");
        double lebar = in.nextDouble();

        // dinding (4 sisi) + langit-langit, lantai tidak dicat
        double luasDinding = 2 * (panjang + lebar) * tinggi;
        double luasLangit = panjang * lebar;
        double luasTotal = luasDinding + luasLangit;

        // cari kombinasi termurah yang cukup menutup seluruh luas
        int maks5 = (int) Math.ceil(luasTotal / COVER_5L);
        int terbaik5 = 0, terbaik1 = 0;
        int biayaTerbaik = Integer.MAX_VALUE;

        for (int n5 = 0; n5 <= maks5; n5++) {
            double sisa = luasTotal - n5 * COVER_5L;
            int n1 = sisa > 0 ? (int) Math.ceil(sisa / COVER_1L) : 0;
            int biaya = n5 * HARGA_5L + n1 * HARGA_1L;
            if (biaya < biayaTerbaik) {
                biayaTerbaik = biaya;
                terbaik5 = n5;
                terbaik1 = n1;
            }
        }

        double literDibutuhkan = luasTotal / COVER_1L;
        System.out.printf(Locale.US, "Luas yang dicat       : %.2f kaki persegi%n", luasTotal);
        System.out.printf(Locale.US, "Cat yang dibutuhkan    : %.2f liter%n", literDibutuhkan);
        System.out.println("Ember 5 liter dibeli   : " + terbaik5);
        System.out.println("Ember 1 liter dibeli   : " + terbaik1);
        System.out.println("Total biaya            : $" + biayaTerbaik);
        in.close();
    }
}
