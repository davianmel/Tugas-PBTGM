// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.1 - Soal 4 sampai 6

public class Student {
    private String name;
    private int credits;
    private double gpa;
    private double gradePoints;

    // constructor
    public Student(String name, int credits, double gradePoints) {
        this.name = name;
        this.credits = credits;
        this.gradePoints = gradePoints;
        this.gpa = hitungIP();
    }

    private double hitungIP() {
        if (credits == 0) return 0;
        return gradePoints / credits;
    }

    // 4a: mengembalikan IP saat ini = poin mutu / kredit
    public double getGPA() {
        return hitungIP();
    }

    // 4b: menerima kredit dan poin mutu baru, lalu memperbarui kredit, poin mutu, dan IP
    public void updateRecord(int newCredits, double newGradePoints) {
        credits += newCredits;
        gradePoints += newGradePoints;
        gpa = hitungIP();
    }

    public String getName() { return name; }
    public int getCredits() { return credits; }
    public double getGradePoints() { return gradePoints; }

    public String toString() {
        return String.format(java.util.Locale.US,
                "%-12s | Kredit: %3d | Poin Mutu: %6.1f | IP: %.2f",
                name, credits, gradePoints, gpa);
    }
}
