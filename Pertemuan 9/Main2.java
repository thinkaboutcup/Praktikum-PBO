
package Pertemuan9;



class Segitiga {
    protected double alas;
    protected double tinggi;

    protected double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}

class HitungSegitiga extends Segitiga {

    HitungSegitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    void tampilkanLuas() {
        System.out.println("Alas segitiga   : " + alas);
        System.out.println("Tinggi segitiga : " + tinggi);
        System.out.println("Luas segitiga   : " + hitungLuas());
    }
}

public class Main2 {
    public static void main(String[] args) {
        HitungSegitiga segitiga = new HitungSegitiga(10, 8);

        segitiga.tampilkanLuas();
    }
}

