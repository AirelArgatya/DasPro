import java.util.Scanner;

public class internet02 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double tidakLayak = 0;

        double internet[] = new double[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Masukkan kecepatan internet ke " + (i + 1) + " : ");
            internet[i] = sc.nextInt();
            if (internet[i] == 0) {
                tidakLayak += 1;
            }
        }
    double rataRata = rataRata(internet, tidakLayak);
    System.out.println("Rata-rata kecepatan internet pelanggan adalah: " + rataRata);

    String status = tentukanStatus(rataRata);
    System.out.println("Status kelayakan internet: " + status);

    sc.close();
    }

    public static double rataRata(double[] internet, double tidakLayak) {
        int total = 0;
        double jumBerhasil = (internet.length - tidakLayak);
        
        for (int i = 0; i < internet.length; i++) {
            total += internet[i];
        }
        if (jumBerhasil == 0) {
            return 0;
        }
        return (double) total / internet.length;
    }

    public static String tentukanStatus(double rataRata) {
        String status;
        if (rataRata >= 20) {
            status = "LAYAK";
        }
        else {
            status = "TIDAK LAYAK";
        }
        return status;
    }

}
