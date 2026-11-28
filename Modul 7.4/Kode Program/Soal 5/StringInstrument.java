// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.4 - Soal 5

// Subclass dari Instrument: alat musik berdawai
public class StringInstrument extends Instrument {
    protected int numStrings;

    public StringInstrument(String name, double price, boolean onSale, int numStrings) {
        super(name, price, onSale);
        this.numStrings = numStrings;
    }

    public int getNumStrings() { return numStrings; }
}
