// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 6.2 - Soal 4

// Soal 4b (logic error) dan 4c (exception).
// Soal 4a (syntax error) TIDAK bisa ditulis di file .java karena program tidak akan
// bisa di-compile; contohnya ada di file "Contoh_Syntax_Error.txt" dan di dokumen Word.
public class SegmenKode {

    public static void main(String[] args) {

        // b. LOGIC ERROR: program berjalan tanpa error, tetapi hasilnya salah.
        // Seharusnya rata-rata nilai 80 dan 90 adalah 85, tetapi kurung lupa ditulis.
        int a = 80, b = 90;
        double rataSalah = a + b / 2;       // hasil 125.0 (SALAH, b dibagi 2 dulu)
        double rataBenar = (a + b) / 2.0;   // hasil 85.0 (BENAR)
        System.out.println("Logic error  : rata-rata (salah) = " + rataSalah);
        System.out.println("Perbaikannya : rata-rata (benar) = " + rataBenar);

        // c. EXCEPTION: terjadi saat program berjalan (runtime).
        // Tanpa try/catch, baris di dalam try akan menghentikan program.
        try {
            int pembagi = 0;
            int hasil = 10 / pembagi; // ArithmeticException
            System.out.println(hasil);
        } catch (ArithmeticException e) {
            System.out.println("Exception    : " + e.getMessage() + " (ArithmeticException ditangani)");
        }
    }
}
