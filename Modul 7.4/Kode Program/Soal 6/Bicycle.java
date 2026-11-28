// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.4 - Soal 6

public class Bicycle extends Vehicle {
    private int numGears;

    public Bicycle(String brand, int numGears) {
        super(brand);
        this.numGears = numGears;
    }

    @Override
    public String describe() {
        return super.describe() + ", sepeda " + numGears + " gigi";
    }
}
