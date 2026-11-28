// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.4 - Soal 6

public class Convertible extends Car {
    private boolean roofDown;

    public Convertible(String brand) {
        super(brand, 2);       // convertible memiliki 2 pintu
        this.roofDown = false;
    }

    public void lowerRoof() {
        roofDown = true;
    }

    @Override
    public String describe() {
        return super.describe() + ", atap " + (roofDown ? "terbuka" : "tertutup");
    }
}
