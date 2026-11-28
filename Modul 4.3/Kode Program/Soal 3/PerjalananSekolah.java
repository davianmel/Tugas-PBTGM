// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 4.3 - Soal 3

import java.util.Scanner;

public class PerjalananSekolah {

    public static void main(String[] args) {
        final int KAPASITAS_BUS = 45;
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan jumlah orang yang mendaftar: ");
        int jumlahOrang = in.nextInt();

        if (jumlahOrang < 0) {
            System.out.println("Jumlah orang tidak boleh negatif.");
        } else {
            // bus hanya dipakai jika terisi penuh -> pembagian integer membulatkan ke bawah
            int jumlahBus = jumlahOrang / KAPASITAS_BUS;
            // sisanya naik van -> operator modulus
            int naikVan = jumlahOrang % KAPASITAS_BUS;

            System.out.println("Jumlah bus yang diperlukan : " + jumlahBus);
            System.out.println("Jumlah orang yang naik van : " + naikVan);
        }
        in.close();
    }
}
