// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 5.1 - Soal 2

import java.util.Locale;
import java.util.Scanner;

// Kalkulator sederhana yang sama, ditulis ulang menggunakan logika IF/ELSE
public class KalkulatorIfElse {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);

        System.out.print("Masukkan bilangan pertama : ");
        double a = in.nextDouble();
        System.out.print("Masukkan bilangan kedua   : ");
        double b = in.nextDouble();
        System.out.print("Masukkan operator (*, +, /, %, -) : ");
        char op = in.next().charAt(0);

        if (op == '*') {
            System.out.println(a + " * " + b + " = " + (a * b));
        } else if (op == '+') {
            System.out.println(a + " + " + b + " = " + (a + b));
        } else if (op == '-') {
            System.out.println(a + " - " + b + " = " + (a - b));
        } else if (op == '/') {
            if (b == 0) {
                System.out.println("Error: tidak bisa membagi dengan nol.");
            } else {
                System.out.println(a + " / " + b + " = " + (a / b));
            }
        } else if (op == '%') {
            if (b == 0) {
                System.out.println("Error: tidak bisa modulus dengan nol.");
            } else {
                System.out.println(a + " % " + b + " = " + (a % b));
            }
        } else {
            System.out.println("Operator tidak dikenal.");
        }
        in.close();
    }
}
