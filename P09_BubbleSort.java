public class P09_BubbleSort {
    static void tampil(int[] x) {
        for (int v : x) System.out.print(v + " ");
        System.out.println();
    }

    static void bubbleSort(int[] x) {
        int n = x.length;
        boolean swapped = true;

        for (int pass = 0; pass < n - 1 && swapped; pass++) {
            swapped = false;
            for (int j = 0; j < n - 1 - pass; j++) {
                if (x[j] > x[j + 1]) {
                    int temp = x[j];
                    x[j] = x[j + 1];
                    x[j + 1] = temp;
                    swapped = true;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] data = {25, 57, 48, 37, 12, 92, 86, 33};
        bubbleSort(data);
        tampil(data);
    }
}