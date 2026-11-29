public class PengunjungCafe02 {

    public static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int nilai : harga) {
            total += nilai;
        }

        return total;
    }

    public static void main(String[] args) {
        System.out.println("Total 1 barang: " + hitungTotalBelanja(10000));

        System.out.println("Total 3 barang: " + hitungTotalBelanja(10000, 15000, 20000));

        System.out.println("Total 5 barang: " + hitungTotalBelanja(5000, 10000, 15000, 20000, 25000));
    }
}