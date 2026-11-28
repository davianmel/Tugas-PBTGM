// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.4 - Soal 5

// Subclass dari StringInstrument
public class Guitar extends StringInstrument {
    private boolean electric;

    public Guitar(String name, double price, boolean onSale, boolean electric) {
        super(name, price, onSale, 6); // gitar memiliki 6 dawai
        this.electric = electric;
    }

    public boolean isElectric() { return electric; }

    public String toString() {
        return name + " (" + (electric ? "elektrik" : "akustik") + ", " + numStrings + " dawai)";
    }
}
