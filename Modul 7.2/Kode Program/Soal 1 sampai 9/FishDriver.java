// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.2 - Soal 1 sampai 9

public class FishDriver {
    public static void main(String[] args) {
        // Soal 6: dua ikan baru
        Fish amber = new Fish("AngelFish", 5);  // sangat ramah
        Fish james = new Fish("Guppy", 3);      // netral

        System.out.println("Amber : " + amber);
        System.out.println("James : " + james);

        // Soal 7: nicestFish dengan dua parameter
        Fish terbaik2 = Fish.nicestFish(amber, james);
        System.out.println("Soal 7 - ikan paling ramah (2 parameter)  : " + terbaik2);

        // Soal 8 dan 9: varargs dengan jumlah ikan bervariasi
        Fish defaultFish = new Fish();
        Fish terbaikBanyak = Fish.nicestFish(james, defaultFish, amber);
        System.out.println("Soal 8 - ikan paling ramah (varargs)      : " + terbaikBanyak);

        // Soal 9: uji dengan ikan pada soal nomor 6 saja
        Fish soal9 = Fish.nicestFish(new Fish[]{amber, james});
        System.out.println("Soal 9 - ikan yang dikembalikan           : " + soal9
                + (soal9 == amber ? " => Amber" : " => James"));
    }
}
