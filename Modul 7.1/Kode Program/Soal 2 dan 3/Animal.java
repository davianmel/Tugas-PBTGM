// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.1 - Soal 2 dan 3

// Class Animal dari soal nomor 2. Dua kesalahan pada kode asli sudah diperbaiki:
//   1) "h = height;"  seharusnya "height = h;"
//   2) "speed = s"    kurang titik koma (;)
public class Animal {
    int weight, height;
    double speed;

    Animal() {
        weight = 50;
        height = 4;
        speed = 2; //miles per hour
    }

    Animal(int w, int h, int s) {
        weight = w;
        height = h;   // diperbaiki
        speed = s;    // diperbaiki (titik koma)
    }

    public double getTime(double miles) { //mendapatkan jumlah jam untuk menempuh jarak ini
        return miles / speed;
    }

    public int getWeight() { return weight; }
    public int getHeight() { return height; }
    public double getSpeed() { return speed; }
}
