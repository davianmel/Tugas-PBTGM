// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.4 - Soal 5

import java.util.Locale;

public class TokoMusik {
    public static void main(String[] args) {
        Guitar g1 = new Guitar("Yamaha F310", 2000000, false, false);
        Guitar g2 = new Guitar("Fender Stratocaster", 10000000, true, true);
        Instrument[] daftar = { g1, g2, new StringInstrument("Biola", 3000000, false, 4) };

        for (int i = 0; i < daftar.length; i++) {
            Instrument it = daftar[i];
            System.out.println(it);
            System.out.printf(Locale.US, "  Harga awal       : Rp %,.0f%n", it.price);
            System.out.printf(Locale.US, "  Harga (getPrice) : Rp %,.0f%s%n", it.getPrice(),
                    it.isOnSale() ? "  (sedang diskon 15%)" : "");
            System.out.printf(Locale.US, "  Harga karyawan   : Rp %,.0f  (75%% dari harga awal)%n", it.getEmployeePrice());
        }
    }
}
