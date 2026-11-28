// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 6.1 - Soal 7

import java.util.Random;

public class Deck {
    Card[] cardArray = new Card[52];
    int nextCard = 0; // indeks kartu berikutnya yang akan dibagikan

    Deck() { //constructor
        int suits = 4;
        int cardType = 13;
        int cardCount = 0;
        for (int i = 1; i <= suits; i++)
            for (int j = 1; j <= cardType; j++) {
                cardArray[cardCount] = new Card(i, j);
                cardCount++;
            }
    }

    public void print() {
        for (int i = 0; i < cardArray.length; i++)
            System.out.println(cardArray[i]);
    }

    // Soal 7a: mengacak deck (algoritma Fisher-Yates)
    public void shuffle() {
        Random rnd = new Random();
        for (int i = cardArray.length - 1; i > 0; i--) {
            int j = rnd.nextInt(i + 1);
            Card temp = cardArray[i];
            cardArray[i] = cardArray[j];
            cardArray[j] = temp;
        }
        nextCard = 0;
    }

    // Mengambil satu kartu dari atas deck
    public Card deal() {
        return cardArray[nextCard++];
    }
}
