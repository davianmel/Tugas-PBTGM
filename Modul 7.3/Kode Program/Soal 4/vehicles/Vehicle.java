// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.3 - Soal 4

package vehicles;

public class Vehicle {

    // static variable: dimiliki class, hanya ada satu salinan
    public static String MAKE = "Augur";
    public static int numVehicles = 0;

    // instance variable: setiap object punya sendiri
    private String chassisNo;
    private String model;

    // constructor
    public Vehicle(String model) {
        numVehicles++;
        this.chassisNo = "ch" + numVehicles;
        this.model = model;   // this dipakai karena nama parameter sama dengan variable
        System.out.println("Vehicle manufactured");
    }

    // Soal 4: nested static class yang juga mewarisi Vehicle
    public static class Engine extends Vehicle {
        private static final String MAKE = "Predicter";
        private static final int CAPACITY = 1600;

        public Engine(String model) {
            super(model);   // kirim model ke constructor Vehicle
        }

        public static String getMake() { return MAKE; }
        public static int getCapacity() { return CAPACITY; }
    }

    // getter dan setter
    public String getChassisNo() { return chassisNo; }
    public void setChassisNo(String chassisNo) { this.chassisNo = chassisNo; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    // Soal 2: mengubah static variable MAKE (nilainya dipakai bersama semua object)
    public void setMake(String make) {
        MAKE = make;
    }

    // Soal 1k: toString menampilkan make, model, dan nomor chassis
    public String toString() {
        return "The vehicle is manufactured by: " + MAKE
                + "\nThe model type is " + model
                + "\nThe chassis number is " + chassisNo
                + "\nThe engine make is " + Engine.getMake()
                + "\nThe engine capacity is " + Engine.getCapacity() + "cc";
    }

    // Soal 1m: method untuk menampilkan total kendaraan yang diproduksi
    public static void printTotal() {
        System.out.println("Number of vehicles manufactured: " + numVehicles);
    }
}
