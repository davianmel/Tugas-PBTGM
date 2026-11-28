// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 6.2 - Soal 2

public class PerbaikanLoop {

    public static void main(String[] args) {
        // Kode asli salah karena ada tanda titik koma (;) setelah for(...),
        // sehingga loop kosong dan blok { } hanya dijalankan SEKALI.
        // Perbaikan: hapus titik koma tersebut.
        String str = "Hello World";
        for (int i = 0; i < 4; i++) {
            System.out.println(str);
            str += "!";
        }
    }
}
