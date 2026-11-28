// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 5.2 - Soal 1

import java.util.Scanner;

public class PesanRahasia {

    // 1=D 2=W 3=E 4=L 5=H 6=O 7=R
    static char tebak(int angka) {
        switch (angka) {
            case 1: return 'D';
            case 2: return 'W';
            case 3: return 'E';
            case 4: return 'L';
            case 5: return 'H';
            case 6: return 'O';
            case 7: return 'R';
            default: return '?'; // belum terpecahkan
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String pesan = "";
        int jumlah = 0;

        System.out.println("Masukkan 10 angka (satu per satu):");
        while (jumlah < 10) {
            System.out.print("Angka ke-" + (jumlah + 1) + ": ");
            if (!in.hasNext()) {
                System.out.println("\nInput berakhir sebelum 10 angka terkumpul.");
                break;
            }
            if (!in.hasNextInt()) {
                in.next(); // buang input yang bukan angka
                System.out.println("Itu bukan angka. Masukkan angka baru.");
                continue;
            }
            int angka = in.nextInt();
            char huruf = tebak(angka);
            if (huruf == '?') {
                System.out.println("Angka " + angka + " belum terpecahkan. Masukkan angka baru.");
            } else {
                pesan += huruf;
                jumlah++;
            }
        }
        System.out.println("Pesan yang diuraikan: " + pesan);
        in.close();
    }
}
