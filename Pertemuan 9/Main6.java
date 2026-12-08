
package Pertemuan9;



class Produk {
    String judul;
    String penulis;

    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik extends Produk {
    int jumlahHalaman;

    Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    void getInfoProduk() {
        System.out.println("=== INFORMASI KOMIK ===");
        System.out.println("Judul          : " + judul);
        System.out.println("Penulis        : " + penulis);
        System.out.println("Jumlah Halaman : " + jumlahHalaman);
    }
}

class Games extends Produk {
    double waktuMain;

    Games(double waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    void getInfoProduk() {
        System.out.println("=== INFORMASI GAMES ===");
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("Waktu Main  : " + waktuMain + " jam");
    }
}

public class Main6 {
    public static void main(String[] args) {

        Komik komik = new Komik(
            120, "One Piece", "Eiichiro Oda"
        );

        Games games = new Games(
            5, "Minecraft", "Markus Persson"
        );

        komik.getInfoProduk();

        System.out.println();

        games.getInfoProduk();
    }
}

