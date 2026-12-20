public class P13_SequentialSearch {
    static int banding, tugas;

    static int cari(int[] x, int target) {
        for (int i = 0; i < x.length; i++) {
            banding++;
            if (x[i] == target) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] x = {25, 57, 48, 37, 12};
        System.out.println("Index: " + cari(x, 37) + " | Banding: " + banding + " | Tugas: " + tugas);
    }
}