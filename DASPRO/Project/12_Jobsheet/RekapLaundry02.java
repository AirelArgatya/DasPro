import java.util.Scanner;

public class RekapLaundry02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumLayanan = sc.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumHari = sc.nextInt();

        String[] layanan = new String[jumLayanan];
        int[] harga = new int[jumLayanan];

        for (int i = 0; i < jumLayanan; i++) {
            System.out.print("Masukkan nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.next();

            System.out.print("Masukkan harga layanan ke-" + (i + 1) + ": ");
            harga[i] = sc.nextInt();
        }

        int[][] hasilInput = inputLaundry(sc, jumLayanan, jumHari);

        printInput(hasilInput, layanan, jumLayanan, jumHari);

        System.out.print("\nPilih nomor layanan: ");
        int idxLayanan = sc.nextInt();

        while (idxLayanan < 1 || idxLayanan > jumLayanan) {
            System.out.print("Layanan tidak terdaftar, masukkan ulang: ");
            idxLayanan = sc.nextInt();
        }

        idxLayanan--;

        int total = totalPerLayanan(hasilInput, idxLayanan, jumHari);
        System.out.println("Total berat " + layanan[idxLayanan] + ": " + total + " kg");

        layananTertinggi(hasilInput, layanan, jumLayanan, jumHari);

        String[] hari = new String[jumHari];
        for (int i = 0; i < jumHari; i++) {
            hari[i] = "Hari ke-" + (i + 1);
        }

        int indexHariTersibuk = hariTersibuk(hasilInput, jumLayanan, jumHari);
        System.out.println("Hari tersibuk adalah " + hari[indexHariTersibuk]);

        ringkasanPendapatan(hasilInput, layanan, harga, jumLayanan, jumHari);

        sc.close();
    }

    public static int[][] inputLaundry(Scanner sc, int jumLayanan, int jumHari) {
        int[][] totalInput = new int[jumLayanan][jumHari];

        for (int i = 0; i < jumLayanan; i++) {
            for (int j = 0; j < jumHari; j++) {
                System.out.print("Masukkan berat " + "layanan ke-" + (i + 1)
                        + " hari ke-" + (j + 1) + ": ");
                totalInput[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        return totalInput;
    }

    public static void printInput(int[][] totalInput, String[] layanan,
            int jumLayanan, int jumHari) {

        System.out.print("Layanan\t\t");

        for (int j = 0; j < jumHari; j++) {
            System.out.print("Hari ke-" + (j + 1) + "\t");
        }

        System.out.println();

        for (int i = 0; i < jumLayanan; i++) {
            System.out.print(layanan[i] + "\t\t");

            for (int j = 0; j < jumHari; j++) {
                System.out.print(totalInput[i][j] + "\t\t");
            }

            System.out.println();
        }
    }

    public static int totalPerLayanan(int[][] totalInput,
            int idxLayanan, int jumHari) {

        int total = 0;

        for (int j = 0; j < jumHari; j++) {
            total += totalInput[idxLayanan][j];
        }

        return total;
    }

    public static void layananTertinggi(int[][] hasilInput,
            String[] layanan, int jumLayanan, int jumHari) {

        int beratTertinggi = 0;
        int nomorBerat = 0;

        for (int i = 0; i < jumLayanan; i++) {
            int total = 0;

            for (int j = 0; j < jumHari; j++) {
                total += hasilInput[i][j];
            }

            if (total > beratTertinggi) {
                beratTertinggi = total;
                nomorBerat = i;
            }
        }

        System.out.println("Layanan dengan berat tertinggi: " + layanan[nomorBerat]);
        System.out.println("Total berat: " + beratTertinggi + " kg");
    }

    public static int hariTersibuk(int[][] hasilInput,
            int jumLayanan, int jumHari) {

        int[] totalHari = new int[jumHari];
        int tertinggi = 0;
        int namaHari = 0;

        for (int i = 0; i < jumLayanan; i++) {
            for (int j = 0; j < jumHari; j++) {
                totalHari[j] += hasilInput[i][j];
            }
        }

        for (int i = 0; i < jumHari; i++) {
            if (totalHari[i] > tertinggi) {
                tertinggi = totalHari[i];
                namaHari = i;
            }
        }

        return namaHari;
    }

    public static void ringkasanPendapatan(int[][] hasilInput,
            String[] layanan, int[] harga, int jumLayanan, int jumHari) {

        int total = 0;

        System.out.println("\n--- RINGKASAN PENDAPATAN ---");

        for (int i = 0; i < jumLayanan; i++) {
            int pendapatanType = 0;

            for (int j = 0; j < jumHari; j++) {
                pendapatanType += hasilInput[i][j] * harga[i];
            }

            System.out.println("Pendapatan " + layanan[i] + ": Rp" + pendapatanType);
            total += pendapatanType;
        }

        System.out.println("Total pendapatan: Rp" + total);
    }
}
