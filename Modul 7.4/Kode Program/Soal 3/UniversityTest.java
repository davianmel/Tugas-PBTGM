// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.4 - Soal 3

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

public class UniversityTest {
    public static void main(String[] args) {
        Student s = new Student("Muhammad", "Davian", "Melvin",
                new GregorianCalendar(2007, Calendar.MARCH, 15).getTime(),
                "20250001", "Ilmu Komputer", "Sarjana", 2029);

        System.out.println("Nama      : " + s.getName());
        System.out.println("NIM       : " + s.getStudentId());
        System.out.println("Jurusan   : " + s.getMajor());
        System.out.println("Gelar     : " + s.getDegree());
        System.out.println("Lulus     : " + s.getExpectedGradYear());

        String[] nilai = {"A", "A-", "B+", "B", "C"};
        double ip = s.calculateGpa(nilai);
        System.out.printf(Locale.US, "IP        : %.2f%n", ip);

        // administrator mengubah jurusan
        s.changeMajor("Matematika");
        System.out.println("Jurusan baru: " + s.getMajor());

        // pengujian nilai yang tidak dikenal
        try {
            s.calculateGpa(new String[]{"A", "Z"});
        } catch (IllegalArgumentException e) {
            System.out.println("Error ditangani: " + e.getMessage());
        }
    }
}
