
package Pertemuan9;



class Hewan {
    String jenisKaki;
    String contohHewan;

    Hewan(String jenisKaki, String contohHewan) {
        this.jenisKaki = jenisKaki;
        this.contohHewan = contohHewan;
    }

    void tampilkan() {
        System.out.println("- " + jenisKaki);
        System.out.println("  Contoh hewan: " + contohHewan);
    }
}

class BerkakiDua extends Hewan {
    BerkakiDua() {
        super("Hewan berkaki dua", "Kangguru, ayam, bebek, dll");
    }
}

class BerkakiEnam extends Hewan {
    BerkakiEnam() {
        super("Hewan berkaki enam", "Capung, nyamuk, kupu-kupu, dll");
    }
}

class BerkakiEmpat extends Hewan {
    BerkakiEmpat() {
        super("Hewan berkaki empat", "Kucing, anjing, kuda, dll");
    }
}

class BerkakiDelapan extends Hewan {
    BerkakiDelapan() {
        super("Hewan berkaki delapan", "Kepiting, laba-laba, dll");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Macam-macam hewan:");

        Hewan h1 = new BerkakiDua();
        Hewan h2 = new BerkakiEnam();
        Hewan h3 = new BerkakiEmpat();
        Hewan h4 = new BerkakiDelapan();

        h1.tampilkan();
        h2.tampilkan();
        h3.tampilkan();
        h4.tampilkan();
    }
}

