
package Pertemuan7;

class Kucing {
    String nama;
    String warna;

    void bersuara() {
        System.out.println(nama + " (" + warna + ") mengeong: Meong!");
    }
}

public class No1 {
    public static void main(String[] args) {
        Kucing kucing1 = new Kucing();
        kucing1.nama = "Momo";
        kucing1.warna = "Hitam";

        Kucing kucing2 = new Kucing();
        kucing2.nama = "Nayeon";
        kucing2.warna = "Putih";

        kucing1.bersuara();
        kucing2.bersuara();
    }
}
