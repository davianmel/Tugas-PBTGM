// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 4.1 - Soal 3
// Ket   : Versi Scanner: jumlah galon diinput pengguna

package galToLit;

import java.util.Locale;
import java.util.Scanner;

public class GalToLit {

    public static void main(String[] args) {

        // Scanner untuk membaca input dari keyboard
        Scanner in = new Scanner(System.in);
        // Locale.US dipakai supaya angka desimal ditulis dengan titik (contoh 2.5),
        // sehingga program tetap berjalan di komputer ber-bahasa Indonesia.
        in.useLocale(Locale.US);

        // declare variables
        double gallons = 0;
        double liters = 0;

        // minta input dari pengguna
        System.out.print("Masukkan jumlah galon (gunakan titik untuk desimal): ");
        gallons = in.nextDouble();

        // calculation
        liters = gallons * 3.785;

        //output the result to user
        System.out.println(gallons + " gallons equals " + liters + " liters");

        in.close();
    }
}
