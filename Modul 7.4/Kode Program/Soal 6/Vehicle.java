// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.4 - Soal 6

// Soal 6: kode lengkap (lembar asli tidak tersedia, sehingga dibuat versi lengkapnya).
// Hierarki:  Vehicle  <-  Car  <-  Convertible
//            Vehicle  <-  Bicycle
public class Vehicle {
    protected String brand;
    protected int speed;

    public Vehicle(String brand) {
        this.brand = brand;
        this.speed = 0;
    }

    public void accelerate(int amount) {
        speed += amount;
    }

    public String describe() {
        return brand + " melaju " + speed + " km/jam";
    }
}
