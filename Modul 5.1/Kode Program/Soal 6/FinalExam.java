// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 5.1 - Soal 6

import java.util.Scanner;

// Program asli ditulis ulang agar hanya memakai SATU pernyataan if (dengan else).
public class FinalExam {

    public static void main(String[] args) {
        double average;
        int daysAbsent;
        Scanner reader = new Scanner(System.in);

        System.out.println("This program will determine if you can get out of the final exam.");
        System.out.println("Please answer the following questions.");
        System.out.println("What is your average in the class?");
        average = reader.nextDouble();
        System.out.println("How many class lectures have you missed?");
        daysAbsent = reader.nextInt();

        // Kedua syarat digabung dengan operator logika && dan ||
        if ((average >= 90 && daysAbsent <= 3) || (average >= 80 && daysAbsent <= 0)) {
            System.out.println("Congratulations! You are exempt from the final exam.");
        } else {
            System.out.println("You are not exempt from the final exam.");
        }
        reader.close();
    }//end of main
}//end of class
