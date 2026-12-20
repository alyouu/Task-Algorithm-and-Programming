public class P10_MergeSort {
    static void tampil(int[] data) {
        for (int angka : data) System.out.print(angka + " ");
        System.out.println();
    }
    static int[] gabung(int[] kiri, int[] kanan) {
        int[] hasil = new int[kiri.length + kanan.length];
        int i = 0; //kiri
        int j = 0; //kanan
        int k = 0; //hasil
        while (i < kiri.length && j < kanan.length) {
            if (kiri[i] <= kanan[j]) {
                hasil[k] = kiri[i];
                i++;
            } else {
                hasil[k] = kanan[j];
                j++;
            }
            k++;
        }
        while (i < kiri.length) {
            hasil[k] = kiri[i];
            i++;
            k++;
        }
        while (j < kanan.length) {
            hasil[k] = kanan[j];
            j++;
            k++;
        }
        return hasil;
    }
    static int[] mergeSort(int[] data) {
        if (data.length <= 1) return data;
        int tengah = data.length / 2;
        int[] kiri = new int[tengah];
        int[] kanan = new int[data.length - tengah];
        for (int i = 0; i < tengah; i++) kiri[i] = data[i];
        for (int i = 0; i < kanan.length; i++) kanan[i] = data[tengah + i];
        kiri = mergeSort(kiri);
        kanan = mergeSort(kanan);
        return gabung(kiri, kanan);
    }
    public static void main(String[] args) {
        int[] data = {25, 57, 48, 37, 12, 92, 86, 33};
        tampil(mergeSort(data));
    }
}