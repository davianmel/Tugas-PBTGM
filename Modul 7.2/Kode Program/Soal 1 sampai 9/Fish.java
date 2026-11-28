// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.2 - Soal 1 sampai 9

// Soal 1: class Fish (public) dengan typeOfFish dan friendliness
public class Fish {

    private String typeOfFish;
    private int friendliness;

    // Soal 2: constructor tanpa argument
    public Fish() {
        typeOfFish = "Unknown";
        friendliness = 3; // tingkat keramahan generik
    }

    // Soal 3: constructor dengan argument (overloading constructor)
    public Fish(String t, int f) {
        typeOfFish = t;
        friendliness = f;
    }

    // Soal 5
    public int getFriendliness() {
        return friendliness;
    }

    public String getTypeOfFish() {
        return typeOfFish;
    }

    // Soal 7: membandingkan dua ikan, mengembalikan yang lebih ramah
    public static Fish nicestFish(Fish a, Fish b) {
        if (a.getFriendliness() >= b.getFriendliness()) {
            return a;
        }
        return b;
    }

    // Soal 8: versi variable argument method (varargs)
    public static Fish nicestFish(Fish... fishes) {
        if (fishes.length == 0) {
            return null;
        }
        Fish temp = fishes[0];
        for (int i = 0; i < fishes.length; i++) {
            if (fishes[i].getFriendliness() > temp.getFriendliness()) {
                temp = fishes[i];
            }
        }
        return temp;
    }

    public String toString() {
        return typeOfFish + " (keramahan " + friendliness + ")";
    }
}
