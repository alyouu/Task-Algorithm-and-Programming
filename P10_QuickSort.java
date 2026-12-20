public class P10_QuickSort {
    static void tampil(int[] data) {
        for (int angka : data) System.out.print(angka + " ");
        System.out.println();
    }
    static void quickSort(int[] data, int awal, int akhir) {
        if (awal >= akhir) return;
        int pivot = data[awal];
        int i = awal; 
        int j = akhir;

        while (i < j) {
            while (i < akhir && data[i] <= pivot) i++;
            while (data[j] > pivot) j--;
            if (i < j) {
                int temp = data[i];
                data[i] = data[j];
                data[j] = temp;
            }
        }
        data[awal] = data[j];
        data[j] = pivot;
        quickSort(data, awal, j - 1);
        quickSort(data, j + 1, akhir);
    }

    public static void main(String[] args) {
        int[] data = {25, 57, 48, 37, 12, 92, 86, 33};
        quickSort(data, 0, data.length - 1);
        tampil(data);
    }
}