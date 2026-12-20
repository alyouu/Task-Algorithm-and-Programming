public class P13_Transposition {
    static int banding, tugas;
    static int cari(int[] x, int target) {
        for (int i = 0; i < x.length; i++) {
            banding++;
            if (x[i] == target) {
                if (i == 0) return 0;
                x[i] = x[i - 1];
                x[i - 1] = target;
                tugas += 2;
                return i - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] x = {25, 57, 48, 37, 12};
        int idx = cari(x, 37);
        for (int v : x) System.out.print(v + " ");
        System.out.println("\nIndex: " + idx + " | Banding: " + banding + " | Tugas: " + tugas);
    }
}