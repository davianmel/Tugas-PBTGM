// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.4 - Soal 6

public class Car extends Vehicle {
    protected int numDoors;

    public Car(String brand, int numDoors) {
        super(brand);          // memanggil constructor Vehicle
        this.numDoors = numDoors;
    }

    @Override
    public String describe() {
        return super.describe() + ", mobil " + numDoors + " pintu";
    }
}
