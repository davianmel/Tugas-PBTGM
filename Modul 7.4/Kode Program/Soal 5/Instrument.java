// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.4 - Soal 5

// Superclass: semua alat musik
public class Instrument {
    protected String name;
    protected double price;       // harga awal
    protected boolean onSale;

    public Instrument(String name, double price, boolean onSale) {
        this.name = name;
        this.price = price;
        this.onSale = onSale;
    }

    // Jika onSale, harga 15% lebih murah
    public double getPrice() {
        if (onSale) {
            return price * 0.85;
        }
        return price;
    }

    // Diskon karyawan 25% -> bayar 75% dari harga awal
    public double getEmployeePrice() {
        return price * 0.75;
    }

    public String getName() { return name; }
    public boolean isOnSale() { return onSale; }
    public void setOnSale(boolean onSale) { this.onSale = onSale; }

    public String toString() {
        return name;
    }
}
