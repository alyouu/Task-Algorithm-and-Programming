public class P13_BinarySearch {
    static int banding, tugas;
    static int cari(int[] x, int target) {
        int awal = 0, akhir = x.length - 1;
        tugas += 2;

        while (awal <= akhir) {
            int tengah = (awal + akhir) / 2;
            banding++;
            tugas++;

            if (target == x[tengah]) return tengah;
            if (target < x[tengah]) akhir = tengah - 1;
            else awal = tengah + 1;
            tugas++;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] x = {61, 87, 154, 170, 275, 426, 503, 512, 612, 653, 765, 897, 908};
        System.out.println("Index: " + cari(x, 512) + " | Banding: " + banding + " | Tugas: " + tugas);
    }
}