
package Pertemuan9;



class Kubus {
    private double sisi;

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }

    public void tampilkanVolume() {
        System.out.println("Panjang sisi kubus : " + sisi);
        System.out.println("Volume kubus       : " + hitungVolume());
    }
}

public class Main3 {
    public static void main(String[] args) {
        Kubus kubus = new Kubus();

        kubus.setSisi(5);
        kubus.tampilkanVolume();
    }
}
