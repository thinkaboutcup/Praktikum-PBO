
package Pertemuan8;
import java.util.Scanner;

class Faktorial {
    int hitung(int n) {
        int hasil = 1;

        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }

        return hasil;
    }
}

public class Main {
   public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Faktorial objek = new Faktorial();

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();

        System.out.println("Hasil faktorial: "
                + objek.hitung(angka));

        input.close();
    }
}

