import java.util.Scanner;
public class penghitunganAbsen {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan angka anda: ");
        int typeAngka = sc.nextInt();
        if (typeAngka % 2 == 0) {
            System.out.print("Fungsi Rekursif: ");
           hitungAbsenGenap(typeAngka);
           System.out.println(" = " + absenGenap(typeAngka));

           System.out.print("Fungsi Iteratif: ");
           hitungAbsenGenap(typeAngka);
           System.out.println(" = " + absenGenapIteratif(typeAngka)); 
        }
        else {
            System.out.print("Fungsi Rekursif: ");
            hitungAbsenGanjil(typeAngka);
            System.out.println(" = " + absenGanjil(typeAngka));

            System.out.print("Fungsi Iteratif: ");
           hitungAbsenGanjil(typeAngka);
           System.out.println(" = " + AbsenGanjilIteratif(typeAngka)); 
        }
        sc.close();
    }
    public static void hitungAbsenGanjil(int typeAngka) {
        if (typeAngka == 1) {
            System.out.print(1); 
        }
        else {
            hitungAbsenGanjil(typeAngka - 1);
            System.out.print(" + " + (typeAngka * 2 -1 ));
        }
    }
    public static void hitungAbsenGenap(int typeAngka) {
        if (typeAngka == 1) {
            System.out.print(2);
        }
        else {
            hitungAbsenGenap(typeAngka - 1);
            System.out.print(" + " + typeAngka * 2); 
        }
    }

    public static int absenGanjil(int typeAngka) {
        if (typeAngka == 1) {
            return 1;
        }
        else {
            return typeAngka * 2 - 1 + absenGanjil(typeAngka - 1);
        }
    }
    public static int absenGenap(int typeAngka) {
        if (typeAngka == 1) {
            return 2;
        }
        else {
            return typeAngka * 2 + absenGenap(typeAngka - 1);
        }
    }
    public static int AbsenGanjilIteratif(int typeAngka) {
        int total = 0;
        for (int i = 1; i <= typeAngka; i++) {
            total += i * 2 - 1;
        }
        return total;
    }
    public static int absenGenapIteratif (int typeAngka) {
        int total = 0;
        for (int i = 1; i <= typeAngka; i++) {
            total += i * 2;
        }
        return total;
    }
}