// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 4.2 - Soal 7 dan 8
// Ket   : Driver class pengujian BankAccount

// Soal 8: driver class untuk menguji object class BankAccount
public class BankAccountDriver {

    public static void main(String[] args) {
        BankAccount akun = new BankAccount("Muhammad Davian Melvin", "1234567890", 500000);

        System.out.println("=== Data Awal ===");
        akun.printInfo();

        System.out.println("\n=== Setor 250000 ===");
        akun.deposit(250000);
        System.out.println("Saldo sekarang: " + akun.getBalance());

        System.out.println("\n=== Tarik 100000 ===");
        akun.withdraw(100000);
        System.out.println("Saldo sekarang: " + akun.getBalance());

        System.out.println("\n=== Tarik 9000000 (melebihi saldo) ===");
        akun.withdraw(9000000);
        System.out.println("Saldo sekarang: " + akun.getBalance());
    }
}
