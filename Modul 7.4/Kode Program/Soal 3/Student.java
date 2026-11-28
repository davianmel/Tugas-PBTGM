// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.4 - Soal 3

import java.util.Date;

// Student adalah jenis dari Person (inheritance dengan extends)
public class Student extends Person {

    // Data pribadi/akademik dibuat private (enkapsulasi), diakses lewat getter
    private String studentId;       // NIM
    private double gpa;             // IP
    private String major;           // jurusan
    private String degree;          // Sarjana / Magister / Doktor
    private int expectedGradYear;   // tahun lulus yang diharapkan

    public Student(String firstName, String middleName, String lastName, Date dateOfBirth,
                   String studentId, String major, String degree, int expectedGradYear) {
        super(firstName, middleName, lastName, dateOfBirth); // constructor superclass
        this.studentId = studentId;
        this.major = major;
        this.degree = degree;
        this.expectedGradYear = expectedGradYear;
        this.gpa = 0.0;
    }

    // method akses (getter)
    public String getStudentId() { return studentId; }
    public double getGpa() { return gpa; }
    public String getMajor() { return major; }
    public String getDegree() { return degree; }
    public int getExpectedGradYear() { return expectedGradYear; }

    // method yang memungkinkan administrator mengubah jurusan mahasiswa
    public void changeMajor(String newMajor) {
        this.major = newMajor;
    }

    // Konversi huruf nilai -> poin nilai
    private double gradeToPoint(String grade) {
        switch (grade.toUpperCase()) {
            case "A":  return 4.0;
            case "A-": return 3.67;
            case "B+": return 3.33;
            case "B":  return 3.0;
            case "B-": return 2.67;
            case "C+": return 2.33;
            case "C":  return 2.0;
            case "D":  return 1.0;
            case "F":  return 0.0;
            default:
                throw new IllegalArgumentException("Nilai tidak dikenal: " + grade);
        }
    }

    // Menghitung IP dari array nilai: rata-rata seluruh poin nilai
    public double calculateGpa(String[] grades) {
        if (grades == null || grades.length == 0) {
            gpa = 0.0;
            return gpa;
        }
        double total = 0;
        for (int i = 0; i < grades.length; i++) {
            total += gradeToPoint(grades[i]);
        }
        gpa = total / grades.length;
        return gpa;
    }
}
