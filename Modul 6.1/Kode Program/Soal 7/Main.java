// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 6.1 - Soal 7

import java.util.Scanner;

public class Main {

    static Scanner in = new Scanner(System.in);

    // Bertanya y/n; jika input habis dianggap "tidak"
    static boolean tanyaKartuLagi() {
        System.out.print("Mau kartu lagi? (y/n): ");
        if (!in.hasNext()) return false;
        return in.next().trim().equalsIgnoreCase("y");
    }

    public static void main(String args[]) {
        // ---- Soal 7a: verifikasi shuffle ----
        Deck d = new Deck();
        System.out.println("5 kartu teratas SEBELUM shuffle:");
        for (int i = 0; i < 5; i++) System.out.println("  " + d.cardArray[i]);
        d.shuffle();
        System.out.println("5 kartu teratas SESUDAH shuffle:");
        for (int i = 0; i < 5; i++) System.out.println("  " + d.cardArray[i]);

        // ---- Soal 7b-7d: permainan 21 (Blackjack sederhana) ----
        System.out.println("\n===== PERMAINAN 21 =====");
        Hand player = new Hand();
        Hand dealer = new Hand();
        player.addCard(d.deal());
        player.addCard(d.deal());
        dealer.addCard(d.deal());
        dealer.addCard(d.deal());

        System.out.println("Kartu Anda:");
        player.print();
        System.out.println("Kartu dealer yang terlihat: " + dealer.cards[0]);

        // Pemain menambah kartu hingga 5 kartu, atau poin > 21, atau memilih berhenti
        while (!player.isFull() && !player.isBust() && tanyaKartuLagi()) {
            player.addCard(d.deal());
            System.out.println("Kartu Anda:");
            player.print();
        }

        if (player.isBust()) {
            System.out.println("Poin Anda melebihi 21. Anda KALAH.");
            return;
        }

        // Dealer berhenti mengambil kartu jika poinnya sudah 16 atau lebih
        while (dealer.getPoints() < 16 && !dealer.isFull()) {
            dealer.addCard(d.deal());
        }
        System.out.println("\nKartu dealer:");
        dealer.print();

        int p = player.getPoints();
        int q = dealer.getPoints();
        if (dealer.isBust()) {
            System.out.println("Dealer melebihi 21. Anda MENANG!");
        } else if (p > q) {
            System.out.println("Anda MENANG! (" + p + " vs " + q + ")");
        } else if (p < q) {
            System.out.println("Anda KALAH. (" + p + " vs " + q + ")");
        } else {
            System.out.println("SERI. (" + p + " vs " + q + ")");
        }
    }
}
