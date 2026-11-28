// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 4.4 - Soal 1

public class TigaCaraString {

    public static void main(String[] args) {
        // Cara 1: string literal
        String myString = "abc";
        System.out.println("Cara 1 (literal)        : " + myString);

        // Cara 2: operator new
        myString = new String("abc");
        System.out.println("Cara 2 (new String)     : " + myString);

        // Cara 3: dari array char
        char[] huruf = {'a', 'b', 'c'};
        myString = new String(huruf);
        System.out.println("Cara 3 (dari char[])    : " + myString);
    }
}
