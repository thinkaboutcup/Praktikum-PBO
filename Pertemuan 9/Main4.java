
package Pertemuan9;



class Hewan {
    String nama;

    void makan() {
        System.out.println(nama + " sedang makan.");
    }
}

class Kucing extends Hewan {

    void display() {
        System.out.println("Nama hewan: " + nama);
    }
}

public class Main4 {
    public static void main(String[] args) {
        Kucing kucing = new Kucing();

        kucing.nama = "Mochi";

        kucing.display();
        kucing.makan();
    }
}
