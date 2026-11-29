import java.util.Scanner;

public class PenjualanCafe {

    static Scanner sc = new Scanner(System.in);

    static String[] menu = {
        "Kopi", "Teh", "Es Kelapa Muda",
        "Roti Bakar", "Gorengan"
    };

    static String[] hari = {
        "Hari ke-1", "Hari ke-2", "Hari ke-3",
        "Hari ke-4", "Hari ke-5", "Hari ke-6", "Hari ke-7"
    };

    static void inputPenjualan(int[][] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nMenu: " + menu[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.print(hari[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilPenjualan(int[][] data) {
        System.out.printf("%-18s", "Menu");

        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%10s", "Hari " + (j + 1));
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", menu[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%10d", data[i][j]);
            }

            System.out.println();
        }
    }

    static int[] hitungTotal(int[][] data) {
        int[] total = new int[data.length];

        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                total[i] += data[i][j];
            }
        }

        return total;
    }

    static int cariTerlaris(int[] total) {
        int terbesar = 0;

        for (int i = 1; i < total.length; i++) {
            if (total[i] > total[terbesar]) {
                terbesar = i;
            }
        }

        return terbesar;
    }

    static double[] hitungRataRata(int[] total, int jumlahHari) {
        double[] rataRata = new double[total.length];

        for (int i = 0; i < total.length; i++) {
            rataRata[i] = (double) total[i] / jumlahHari;
        }

        return rataRata;
    }

    public static void main(String[] args) {

        int[][] penjualan = new int[5][7];

        inputPenjualan(penjualan);

        System.out.println("\n=== DATA PENJUALAN ===");
        tampilPenjualan(penjualan);

        int[] total = hitungTotal(penjualan);
        double[] rata = hitungRataRata(total, 7);

        System.out.println("\n=== TOTAL DAN RATA-RATA PENJUALAN ===");

        for (int i = 0; i < menu.length; i++) {
            System.out.println(menu[i]);
            System.out.println("Total      : " + total[i]);
            System.out.printf("Rata-rata  : %.2f\n\n", rata[i]);
        }

        int terlaris = cariTerlaris(total);

        System.out.println("=== MENU TERLARIS ===");
        System.out.println("Menu       : " + menu[terlaris]);
        System.out.println("Total      : " + total[terlaris]);
    }
}
