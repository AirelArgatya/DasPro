import java.util.Scanner;

public class pegawai02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai anda: ");
        int jumlah_pegawai = sc.nextInt();

        int[] jamTerbanyak = new int[jumlah_pegawai];

        int[][] jamKerjaPegawai = new int[jumlah_pegawai][5];
        for (int i = 0; i < jumlah_pegawai; i++) {
            System.out.println("Karyawan ke " + (i + 1) + ":");
            for (int j = 0; j < 5; j++) {
                System.out.print("Masukkan jam kerja pegawai ke " + (i + 1) + " Hari ke " + (j + 1) + " anda: ");
                jamKerjaPegawai[i][j] = sc.nextInt();
                if (jamKerjaPegawai[i][j] > 12 || jamKerjaPegawai[i][j] < 1) {
                    do {
                        System.out.println("Jam kerja harus di antara 0 - 12: ");
                        System.out
                                .print("Masukkan jam kerja pegawai ke " + (i + 1) + " Hari ke " + (j + 1) + " anda: ");
                        jamKerjaPegawai[i][j] = sc.nextInt();
                    } while (jamKerjaPegawai[i][j] > 12 || jamKerjaPegawai[i][j] < 1);
                }
            }
        }

        System.out.println();

        jamTerbanyak = cariJamTerbanyak(jamKerjaPegawai);
        for (int i = 0; i < jumlah_pegawai; i++) {
            System.out.println("Jam kerja terbanyak karyawan ke " + (i + 1) + " adalah: " + jamTerbanyak[i]);
        }
        int karyawanLembur [] = new int [jumlah_pegawai];
        karyawanLembur = tentukanJamLembur(jamKerjaPegawai);

        String status;
        for (int i = 0; i < karyawanLembur.length; i++) {
            if (karyawanLembur[i] >= 40) {
                status = "LEMBUR";
            }
            else {
                status = "TIDAK LEMBUR";
            }
            System.out.println("Status karyawan " + (i+1) + " Adalah: " + status);
            System.out.println("Dengan total jam kerja: " + karyawanLembur[i]);
            System.out.println();
        }
        int totalHarian [] = new int [5];
        int hariTersibuk = 0;
        int angkaHariTersibuk = 0;
        for (int i= 0; i < 5; i++) {
            for (int j = 0; j < jumlah_pegawai; j++) {
                totalHarian[i] += jamKerjaPegawai[j][i];
            }
            if (totalHarian[i] > hariTersibuk) {
                hariTersibuk = totalHarian[i];
                angkaHariTersibuk = (i+1);
            }
        }
        System.out.println("Hari tersibuk adalah hari ke - " + angkaHariTersibuk);
        System.out.println("Dengan total: " + hariTersibuk);
    }

    public static int[] cariJamTerbanyak(int jamKerjaPegawai[][]) {
        int jamTerbanyak = 0;
        int[] karyawanLockIn = new int[jamKerjaPegawai.length];
        for (int i = 0; i < jamKerjaPegawai.length; i++) {
            for (int j = 0; j < 5; j++) {
                if (jamKerjaPegawai[i][j] > jamTerbanyak) {
                    jamTerbanyak = jamKerjaPegawai[i][j];
                }
                karyawanLockIn[i] = jamTerbanyak;
            }
            jamTerbanyak = 0;
        }
        return karyawanLockIn;
    }

    public static int []tentukanJamLembur(int jamKerjaPegawai[][]) {
        int total = 0;
        int karyawanLembur [] = new int [jamKerjaPegawai.length];
        for (int i = 0; i < jamKerjaPegawai.length; i++) {
            for (int j = 0; j < 5; j++) {
                total += jamKerjaPegawai[i][j];
            }
            karyawanLembur[i] = total;
            total = 0;
        }
        return karyawanLembur;
    }
}
