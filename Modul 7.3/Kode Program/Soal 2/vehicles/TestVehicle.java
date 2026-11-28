// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.3 - Soal 2

package vehicles;

public class TestVehicle {
    public static void main(String[] args) {
        System.out.println("Manufacturer: " + Vehicle.MAKE);
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);

        Vehicle vehicle1 = new Vehicle("Vision");
        System.out.println(vehicle1);

        Vehicle vehicle2 = new Vehicle("Edict");
        System.out.println(vehicle2);

        // Soal 2: mengubah MAKE lewat vehicle2 -> vehicle1 ikut berubah
        vehicle2.setMake("Seer");
        System.out.println("\n--- Setelah vehicle2.setMake(\"Seer\") ---");
        System.out.println(vehicle1);
        System.out.println(vehicle2);

        Vehicle.printTotal();
    }
}
