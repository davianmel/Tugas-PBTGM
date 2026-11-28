// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 4.3 - Soal 1

import java.util.Locale;
import java.util.Scanner;

public class LuasSegitiga {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US); // desimal memakai titik

        System.out.print("Masukkan alas segitiga   : ");
        double alas = in.nextDouble();
        System.out.print("Masukkan tinggi segitiga : ");
        double tinggi = in.nextDouble();

        // A = (1/2) x b x h  -> ditulis 0.5 agar tidak terjadi pembagian integer (1/2 = 0)
        double luas = 0.5 * alas * tinggi;

        System.out.println("Luas segitiga = " + luas);
        in.close();
    }
}
