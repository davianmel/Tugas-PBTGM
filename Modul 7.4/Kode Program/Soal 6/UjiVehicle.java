// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.4 - Soal 6

public class UjiVehicle {
    public static void main(String[] args) {
        Car mobil = new Car("Toyota", 4);
        mobil.accelerate(60);

        Bicycle sepeda = new Bicycle("Polygon", 21);
        sepeda.accelerate(15);

        Convertible cabrio = new Convertible("Mazda MX-5");
        cabrio.accelerate(80);
        cabrio.lowerRoof();

        System.out.println(mobil.describe());
        System.out.println(sepeda.describe());
        System.out.println(cabrio.describe());
    }
}
