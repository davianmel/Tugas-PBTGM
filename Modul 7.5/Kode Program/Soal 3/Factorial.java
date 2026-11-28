// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.5 - Soal 3

// Soal 3: override toString() agar menghasilkan
// "Factorial: 10! = 1 * 2 * 3 * 4 * 5 * 6 * 7 * 8 * 9 * 10 = 3628800"
public class Factorial {

    public int num;   // nilai global public

    public Factorial(int num) {
        this.num = num;
    }

    // getFactorial dari soal berisi bug (i tidak dideklarasikan, factorial belum
    // diinisialisasi, dan loop memakai num sehingga tidak pernah berhenti).
    // Versi yang sudah diperbaiki:
    int getFactorial() {
        int factorial = 1;
        for (int i = num; i > 0; i--) {
            factorial *= i;
        }
        return factorial;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Factorial: " + num + "! = ");
        if (num <= 1) {
            sb.append(getFactorial());   // 0! dan 1! sama dengan 1
            return sb.toString();
        }
        for (int i = 1; i <= num; i++) {
            sb.append(i);
            if (i < num) sb.append(" * ");
        }
        sb.append(" = ").append(getFactorial());
        return sb.toString();
    }

    public static void main(String[] args) {
        Factorial f = new Factorial(10);
        System.out.println(f);          // memanggil toString() otomatis
        System.out.println(new Factorial(5));
        System.out.println(new Factorial(0));
    }
}
