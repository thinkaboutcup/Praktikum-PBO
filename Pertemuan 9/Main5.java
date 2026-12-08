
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

    Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Jenis Produk: Komik");
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
    }
}

class Games extends Produk {

    Games(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Jenis Produk: Games");
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
    }
}

public class Main5 {
    public static void main(String[] args) {

        Komik komik = new Komik("One Piece", "Eiichiro Oda");
        Games games = new Games("Minecraft", "Markus Persson");

        System.out.println("=== DATA KOMIK ===");
        komik.getInfoProduk();

        System.out.println();

        System.out.println("=== DATA GAMES ===");
        games.getInfoProduk();
    }
}

