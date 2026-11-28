// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 4.2 - Soal 4 dan 5
// Ket   : Object class Student

// Soal 4: object class sederhana bernama Student
public class Student {

    // variable sesuai ketentuan soal: fName, lName, stuId, stuStatus
    String fName;
    String lName;
    String stuId;
    String stuStatus;

    // constructor
    public Student(String fName, String lName, String stuId, String stuStatus) {
        this.fName = fName;
        this.lName = lName;
        this.stuId = stuId;
        this.stuStatus = stuStatus;
    }

    // method untuk mencetak informasi mahasiswa sesuai format soal
    public void printInfo() {
        System.out.println("Student Name: " + fName + " " + lName);
        System.out.println("Student ID: " + stuId);
        System.out.println("Student Status: " + stuStatus);
    }
}
