
import java.util.Scanner;

public class NilaiMhs02 {

    public static double hitungNilaiAkhir(int kuis, int uts, int uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String jawaban;
        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        do {
            System.out.println("\n=== INPUT NILAI MAHASISWA ===");

            System.out.print("Masukkan nama mahasiswa: ");
            String nama = sc.nextLine();

            int nilaiKuis;
            do {
                System.out.print("Masukkan nilai Kuis: ");
                nilaiKuis = sc.nextInt();

                if (nilaiKuis < 0 || nilaiKuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (nilaiKuis < 0 || nilaiKuis > 100);

            int nilaiUTS;
            do {
                System.out.print("Masukkan nilai UTS: ");
                nilaiUTS = sc.nextInt();

                if (nilaiUTS < 0 || nilaiUTS > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (nilaiUTS < 0 || nilaiUTS > 100);

            int nilaiUAS;
            do {
                System.out.print("Masukkan nilai UAS: ");
                nilaiUAS = sc.nextInt();

                if (nilaiUAS < 0 || nilaiUAS > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (nilaiUAS < 0 || nilaiUAS > 100);

            int nilaiTugas[] = new int[5];
            int totalTugas = 0;

            for (int i = 0; i < 5; i++) {
                do {
                    System.out.print("Masukkan nilai Tugas ke-" + (i + 1) + ": ");
                    nilaiTugas[i] = sc.nextInt();

                    if (nilaiTugas[i] < 0 || nilaiTugas[i] > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (nilaiTugas[i] < 0 || nilaiTugas[i] > 100);

                totalTugas += nilaiTugas[i];
            }

            double rataTugas = totalTugas / 5.0;

            double na = hitungNilaiAkhir(nilaiKuis, nilaiUTS, nilaiUAS, rataTugas);
            String status = tentukanStatus(na);

            System.out.println("\n=== HASIL NILAI MAHASISWA ===");
            System.out.println("Nama: " + nama);
            System.out.println("Nilai Akhir: " + na);
            System.out.println("Status: " + status);

            jumlahMhs++;

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            sc.nextLine();

            System.out.print("\nTambah mahasiswa? (y/t): ");
            jawaban = sc.nextLine();

        } while (jawaban.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP AKHIR ===");
        System.out.println("Jumlah mahasiswa: " + jumlahMhs);
        System.out.println("Jumlah lulus: " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}
