// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 4.2 - Soal 7 dan 8
// Ket   : Object class BankAccount

// Soal 7: programmer-created object class (lembar kerja asli tidak tersedia,
// sehingga dibuat versi lengkap sendiri dengan struktur: variable, constructor, method).
public class BankAccount {

    // class variable (instance variable)
    private String owner;
    private String accountNumber;
    private double balance;

    // constructor
    public BankAccount(String owner, String accountNumber, double initialBalance) {
        this.owner = owner;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    // method untuk menyetor uang
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        } else {
            System.out.println("Jumlah setoran harus lebih dari 0.");
        }
    }

    // method untuk menarik uang
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            return true;
        }
        System.out.println("Penarikan gagal: saldo tidak cukup atau jumlah tidak valid.");
        return false;
    }

    // method untuk mengambil informasi (getter)
    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    // method untuk mencetak informasi rekening
    public void printInfo() {
        System.out.println("Pemilik        : " + owner);
        System.out.println("Nomor Rekening : " + accountNumber);
        System.out.println("Saldo          : " + balance);
    }
}
