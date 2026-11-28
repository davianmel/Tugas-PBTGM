// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 6.1 - Soal 7

// Soal 7b-7d: Hand berisi array dari 5 referensi Card
public class Hand {
    Card[] cards = new Card[5];
    int count = 0;

    public void addCard(Card c) {
        if (count < cards.length) {
            cards[count] = c;
            count++;
        }
    }

    // Soal 7c: jika total > 21, Ace yang bernilai 11 diturunkan menjadi 1 (kurang 10)
    public int getPoints() {
        int total = 0;
        int aces = 0;
        for (int i = 0; i < count; i++) {
            total += cards[i].points;
            if (cards[i].isAce()) aces++;
        }
        while (total > 21 && aces > 0) {
            total -= 10;
            aces--;
        }
        return total;
    }

    public boolean isFull() {
        return count == cards.length;
    }

    public boolean isBust() {
        return getPoints() > 21;
    }

    public void print() {
        for (int i = 0; i < count; i++) {
            System.out.println("  " + cards[i]);
        }
        System.out.println("  Total poin: " + getPoints());
    }
}
