// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.1 - Soal 4 sampai 6

public class StudentDriver {
    public static void main(String[] args) {
        // Soal 5: tiga instance Student
        Student mary = new Student("Mary Jones", 14, 46);
        Student john = new Student("John Stiner", 60, 173);
        Student ari = new Student("Ari Samala", 31, 69);

        System.out.println("=== Data awal ===");
        System.out.println(mary);
        System.out.println(john);
        System.out.println(ari);

        // Soal 6: tambah 13 kredit dan 52 poin mutu untuk Ari Samala
        ari.updateRecord(13, 52);
        System.out.println("\n=== Setelah Ari Samala ditambah 13 kredit dan 52 poin mutu ===");
        System.out.println(ari);
    }
}
