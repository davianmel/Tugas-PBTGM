// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.1 - Soal 7

public class Main {
    public static void main(String args[]) {
        int suitNumber = (int) (Math.random() * 4.0 + 1);
        int faceNumber = (int) (Math.random() * 13.0 + 1);
        Card newCard = new Card(suitNumber, faceNumber);
        System.out.println(newCard);

        // Tambahan: sebuah Card acak kedua
        int suitNumber2 = (int) (Math.random() * 4.0 + 1);
        int faceNumber2 = (int) (Math.random() * 13.0 + 1);
        Card secondCard = new Card(suitNumber2, faceNumber2);
        System.out.println(secondCard);
    }
}
