// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 5.1 - Soal 1

public class OperatorTernary {

    public static void main(String[] args) {
        int x = 5;

        // Versi if/else
        boolean hasil1;
        if (x <= 7) {
            hasil1 = true;
        } else {
            hasil1 = false;
        }

        // Versi operator ternary: kondisi ? nilaiJikaTrue : nilaiJikaFalse
        boolean hasil2 = (x <= 7) ? true : false;

        System.out.println("x = " + x);
        System.out.println("Hasil if/else : " + hasil1);
        System.out.println("Hasil ternary : " + hasil2);
    }
}
