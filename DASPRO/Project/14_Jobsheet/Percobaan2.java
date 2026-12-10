import java.util.Scanner;

public class Percobaan2 {

    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return 1;
        } else {
            return (x * hitungPangkat(x, y - 1));
        }
    }

    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;
        for (int i = 1; i <= y; i++) {
            hasil = hasil * x;
        }
        return hasil;
    }

    static void cetakDeret(int x, int y) {
        for (int i = 1; i <= y; i++) {
            System.out.print(x);
            if (i < y) {
                System.out.print(" x ");
            }
        }
        System.out.print(" x 1");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int bilangan, pangkat;

        System.out.print("Bilangan yang dihitung: ");
        bilangan = sc.nextInt();

        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();

        System.out.println("\nPerhitungan Rekursif:");
        cetakDeret(bilangan, pangkat);
        System.out.println(" = " + hitungPangkat(bilangan, pangkat));

        System.out.println("\n\nPerhitungan Iteratif:");
        cetakDeret(bilangan, pangkat);
        System.out.println(" = " + hitungPangkatIteratif(bilangan, pangkat));

        sc.close();
    }
}
