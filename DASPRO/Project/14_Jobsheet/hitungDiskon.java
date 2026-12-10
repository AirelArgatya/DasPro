import java.util.Scanner;
public class hitungDiskon {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);  

    double hargaAwal, tahapDiskon;
    System.out.print("Masukkan harga awal anda: ");
    hargaAwal = sc.nextDouble();

    System.out.print("Masukkan tahapan diskon: ");
    tahapDiskon = sc.nextDouble();

    System.out.println();
    System.out.print("Harga Akhir: " + hitungDiskon(hargaAwal, tahapDiskon));
    sc.close();
    }
    
    public static double hitungDiskon (double hargaAwal, double tahapDiskon) {
        if (tahapDiskon == 1) {
            return hargaAwal - (hargaAwal / 10);

        }
        else {
            double hargaSebelumnya = hitungDiskon(hargaAwal, tahapDiskon - 1);
            return hargaSebelumnya - (hargaSebelumnya / 10);
        }
    }
}
