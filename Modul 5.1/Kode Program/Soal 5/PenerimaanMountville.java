// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 5.1 - Soal 5

import java.util.Locale;
import java.util.Scanner;

public class PenerimaanMountville {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);

        System.out.print("Apakah Anda valedictorian/salutatorian? (y/n): ");
        boolean peringkatTeratas = in.next().equalsIgnoreCase("y");
        System.out.print("Jumlah siswa di sekolah Anda: ");
        int jumlahSiswa = in.nextInt();
        System.out.print("GPA Anda: ");
        double gpa = in.nextDouble();
        System.out.print("Skor SAT Anda: ");
        int sat = in.nextInt();

        boolean kriteria1 = peringkatTeratas && jumlahSiswa >= 1400;
        boolean kriteria2 = gpa >= 4.0 && sat >= 1100;
        boolean kriteria3 = gpa >= 3.5 && sat >= 1300;
        boolean kriteria4 = gpa >= 3.0 && sat >= 1500;

        if (kriteria1 || kriteria2 || kriteria3 || kriteria4) {
            System.out.println("Selamat! Anda DITERIMA di Mountville University.");
        } else {
            System.out.println("Maaf, Anda TIDAK diterima di Mountville University.");
        }
        in.close();
    }
}
