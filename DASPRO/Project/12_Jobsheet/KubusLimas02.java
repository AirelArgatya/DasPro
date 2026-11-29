import java.util.Scanner;
public class KubusLimas02 {
    
    public static int luasPersegi(int s) {
        return s*s;
    }

    public static int volumeKubus(int s) {
        return s*s*s;
    }    

    public static int luasPermukaanKubus(int s) {
        return luasPersegi(s) * 6;
    }

    public static double volumeLimasPersegi(int s, int t) {
        return (1.00 / 3.00) * luasPersegi(s) * t;
    }


public static void main (String[] args) {
Scanner sc = new Scanner(System.in);

int pilihan;

do {
    System.out.print("1. Luas Persegi \n2. Volume Kubus \n3. Luas Permukaan Kubus \n4. Volume Limas Persegi \nMasukkan pilihan anda: ");
    pilihan = sc.nextInt();
    System.out.println();

    if (pilihan < 0 || pilihan > 4) {
        System.out.println("Opsi tidak tersedia...");
        break;
    }

    System.out.print("Masukkan nilai sisi: ");
    int s = sc.nextInt();

    System.out.print("Masukkan nilai tinggi: ");
    int t = sc.nextInt();

    if (pilihan == 1) {
        System.out.println("Luas persegi anda adalah: " + luasPersegi(s));  
    }

    if (pilihan == 2) {
        System.out.println("Volume aubus anda adalah: " +  volumeKubus(s)); 
    }

    if (pilihan == 3) {
        System.out.println("Luas permukaan kubus anda adalah: " + luasPermukaanKubus(s));
    }

    if (pilihan == 4) {
        System.out.println("Volume limas persegi anda adalah: " + volumeLimasPersegi(s, t));
    }
    System.out.println();

    } while (pilihan != 0);

    }
}