// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.1 - Soal 2 dan 3

public class AnimalDriver {
    public static void main(String[] args) {
        Animal animal1 = new Animal();            // constructor tanpa parameter
        Animal animal2 = new Animal(80, 6, 10);   // constructor dengan parameter

        System.out.println("Animal #1 memiliki kecepatan " + animal1.getSpeed() + ".");
        System.out.println("Animal #2 memiliki kecepatan " + animal2.getSpeed() + ".");
    }
}
