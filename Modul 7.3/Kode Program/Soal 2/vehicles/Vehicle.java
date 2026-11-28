// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.3 - Soal 2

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
                + "\nThe chassis number is " + chassisNo;
    }

    // Soal 1m: method untuk menampilkan total kendaraan yang diproduksi
    public static void printTotal() {
        System.out.println("Number of vehicles manufactured: " + numVehicles);
    }
}
