// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.1 - Soal 1

public class ShapeTest {
    public static void main(String[] args) {
        Shape s1 = new Shape();
        Shape s2 = new Shape(4, true);
        System.out.println(s1);
        System.out.println(s2);

        s1.setNumSides(5);
        s1.setRegular(true);
        System.out.println("Setelah setter: " + s1);
        System.out.println("Jumlah sisi s2 = " + s2.getNumSides());
    }
}
