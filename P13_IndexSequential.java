public class P13_IndexSequential {
    static int banding, tugas;
    static int cari(int[] x, int[] kIdx, int[] pIdx, int target) {
        int i = 0;
        while (i < kIdx.length && kIdx[i] <= target) {
            banding++;
            i++;
        }
        int awal = 0, akhir = x.length - 1;
        if (i > 0) awal = pIdx[i - 1];
        if (i < kIdx.length) akhir = pIdx[i] - 1;
        tugas += 2;

        for (int j = awal; j <= akhir; j++) {
            banding++;
            if (x[j] == target) return j;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] x = {115, 321, 409, 540, 592, 602, 741, 876};
        int idx = cari(x, new int[]{321, 592, 876}, new int[]{1, 4, 7}, 602);
        System.out.println("Index: " + idx + " | Banding: " + banding + " | Tugas: " + tugas);
    }
}