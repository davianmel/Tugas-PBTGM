// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.1 - Soal 1

public class Shape {
    private int numSides;
    private boolean regular;

    // constructor 1: tanpa parameter (default: segitiga tidak beraturan)
    public Shape() {
        this.numSides = 3;
        this.regular = false;
    }

    // constructor 2: dengan parameter
    public Shape(int numSides, boolean regular) {
        this.numSides = numSides;
        this.regular = regular;
    }

    // getter
    public int getNumSides() { return numSides; }
    public boolean isRegular() { return regular; }

    // setter
    public void setNumSides(int numSides) { this.numSides = numSides; }
    public void setRegular(boolean regular) { this.regular = regular; }

    public String toString() {
        return "Shape dengan " + numSides + " sisi, beraturan: " + regular;
    }
}
