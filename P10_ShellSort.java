public class P10_ShellSort {
    static void tampil(int[] data) {
        for (int angka : data) System.out.print(angka + " ");
        System.out.println();
    }

    static void shellSort(int[] data, int[] daftarGap) {
        for (int gap : daftarGap) {
            for (int i = gap; i < data.length; i++) {
                int temp = data[i];
                int j = i;

                while (j >= gap && data[j - gap] > temp) {
                    data[j] = data[j - gap];
                    j = j - gap;
                }
                data[j] = temp;
            }
        }
    }

    public static void main(String[] args) {
        int[] data = {25, 57, 48, 37, 12, 92, 86, 33};
        shellSort(data, new int[]{5, 3, 1});
        tampil(data);
    }
}