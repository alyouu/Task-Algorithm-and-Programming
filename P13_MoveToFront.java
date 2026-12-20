public class P13_MoveToFront {
    static int banding, tugas;
    static int cari(int[] x, int target) {
        for (int i = 0; i < x.length; i++) {
            banding++;
            if (x[i] == target) {
                if (i > 0) {
                    for (int j = i; j > 0; j--) {
                        x[j] = x[j - 1];
                        tugas++;
                    }
                    x[0] = target;
                    tugas++;
                }
                return 0;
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