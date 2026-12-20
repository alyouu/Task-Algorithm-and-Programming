public class P09_InsertionSort {

    static void tampil(int[] x) {
        for (int v : x) System.out.print(v + " ");
        System.out.println();
    }

    static void insertionSort(int[] x) {
        int n = x.length;

        for (int i = 1; i < n; i++) {
            int y = x[i];
            int j = i - 1;
            while (j >= 0 && y < x[j]) {
                x[j + 1] = x[j];
                j--;
            }
            x[j + 1] = y;
        }
    }
    public static void main(String[] args) {
        int[] data = {25, 57, 48, 37, 12, 92, 86, 33};
        insertionSort(data);
        tampil(data);
    }
}