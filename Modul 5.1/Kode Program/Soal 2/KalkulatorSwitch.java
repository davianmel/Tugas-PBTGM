// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 5.1 - Soal 2

import java.util.Locale;
import java.util.Scanner;

// Kalkulator sederhana menggunakan logika SWITCH
public class KalkulatorSwitch {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);

        System.out.print("Masukkan bilangan pertama : ");
        double a = in.nextDouble();
        System.out.print("Masukkan bilangan kedua   : ");
        double b = in.nextDouble();
        System.out.print("Masukkan operator (*, +, /, %, -) : ");
        char op = in.next().charAt(0);

        double hasil = 0;
        boolean valid = true;

        switch (op) {
            case '*':
                hasil = a * b;
                break;
            case '+':
                hasil = a + b;
                break;
            case '-':
                hasil = a - b;
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Error: tidak bisa membagi dengan nol.");
                    valid = false;
                } else {
                    hasil = a / b;
                }
                break;
            case '%':
                if (b == 0) {
                    System.out.println("Error: tidak bisa modulus dengan nol.");
                    valid = false;
                } else {
                    hasil = a % b;
                }
                break;
            default:
                System.out.println("Operator tidak dikenal.");
                valid = false;
        }

        if (valid) {
            System.out.println(a + " " + op + " " + b + " = " + hasil);
        }
        in.close();
    }
}
