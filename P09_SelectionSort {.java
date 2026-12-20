public class P09_SelectionSort {
    static void tampil(int[] x) {
        for (int v : x) System.out.print(v + " ");
        System.out.println();
    }

    static void selectionSort(int[] x) {
        int n = x.length;

        for (int i = n - 1; i > 0; i--) {
            int maxIdx = 0;
            for (int j = 1; j <= i; j++) {
                if (x[j] > x[maxIdx]) maxIdx = j;
            }
            int temp = x[maxIdx];
            x[maxIdx] = x[i];
            x[i] = temp;
        }
    }

    public static void main(String[] args) {
        int[] data = {25, 57, 48, 37, 12, 92, 86, 33};
        selectionSort(data);
        tampil(data);
    }
}