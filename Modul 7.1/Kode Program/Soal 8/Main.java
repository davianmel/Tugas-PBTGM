// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.1 - Soal 8

import java.util.Scanner;

public class Main {

    static Card kartuAcak() {
        int suitNumber = (int) (Math.random() * 4.0 + 1);
        int faceNumber = (int) (Math.random() * 13.0 + 1);
        return new Card(suitNumber, faceNumber);
    }

    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        Card[] hand = new Card[5];
        int jumlah = 0;
        int total = 0;

        // Dua kartu acak pertama
        hand[jumlah] = kartuAcak(); total += hand[jumlah].points; jumlah++;
        hand[jumlah] = kartuAcak(); total += hand[jumlah].points; jumlah++;

        System.out.println(hand[0]);
        System.out.println(hand[1]);
        // 8a: total poin dua kartu
        System.out.println("Total poin: " + total);

        // 8b dan 8c: loop sampai poin > 21, pengguna berhenti, atau kartu mencapai 5
        while (total <= 21 && jumlah < 5) {
            System.out.print("Mau kartu lagi? (y/n): ");
            if (!in.hasNext() || !in.next().equalsIgnoreCase("y")) {
                break;
            }
            hand[jumlah] = kartuAcak();
            total += hand[jumlah].points;
            jumlah++;

            System.out.println("Kartu baru: " + hand[jumlah - 1]);
            System.out.println("Kartu di Hand:");
            for (int i = 0; i < jumlah; i++) System.out.println("  " + hand[i]);
            System.out.println("Total poin: " + total);
        }

        if (total > 21) {
            System.out.println("Poin melebihi 21. Anda kalah!");
        } else if (jumlah == 5) {
            System.out.println("Hand sudah penuh (5 kartu).");
        } else {
            System.out.println("Anda berhenti dengan total poin " + total + ".");
        }
        in.close();
    }
}
