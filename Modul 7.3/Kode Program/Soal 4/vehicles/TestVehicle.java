// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.3 - Soal 4

package vehicles;

public class TestVehicle {
    public static void main(String[] args) {
        System.out.println("Manufacturer: " + Vehicle.MAKE);
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);

        Vehicle vehicle1 = new Vehicle("Vision");
        System.out.println(vehicle1);

        Vehicle vehicle2 = new Vehicle("Edict");
        System.out.println(vehicle2);

        vehicle2.setMake("Seer");
        System.out.println("\n--- Setelah vehicle2.setMake(\"Seer\") ---");
        System.out.println(vehicle1);
        System.out.println(vehicle2);

        // Soal 4d: object Engine bernama vehicle3 (di atas baris total kendaraan)
        Vehicle.Engine vehicle3 = new Vehicle.Engine("Fortune");

        // Soal 4e: memakai getter yang sesuai
        System.out.println("Vehicle number " + vehicle3.getChassisNo()
                + " is a " + vehicle3.getModel()
                + " model and has an engine capacity of "
                + Vehicle.Engine.getCapacity() + "cc");

        // Soal 4f: baris di bawah TIDAK bisa dipakai pada vehicle1/vehicle2 karena
        // class Vehicle tidak memiliki method getCapacity() (itu milik Engine):
        // System.out.println(vehicle1.getCapacity());   // error saat compile

        Vehicle.printTotal();
    }
}
