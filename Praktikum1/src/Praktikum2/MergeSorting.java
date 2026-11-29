package Praktikum2;

import java.util.Arrays;

public class MergeSorting {

    static int langkahPerbandingan = 0;

    public static void mergeSort(int[] arr, int kiri, int kanan) {
        if (kiri < kanan) {
            int tengah = kiri + (kanan - kiri) / 2;
            mergeSort(arr, kiri, tengah);
            mergeSort(arr, tengah + 1, kanan);
            merge(arr, kiri, tengah, kanan);
        }
    }

    private static void merge(int[] arr, int kiri, int tengah, int kanan) {
        int n1 = tengah - kiri + 1;
        int n2 = kanan - tengah;
 
        int[] L = new int[n1];
        int[] R = new int[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[kiri + i];
        for (int j = 0; j < n2; j++) R[j] = arr[tengah + 1 + j];
 
        int i = 0, j = 0, k = kiri;
        while (i < n1 && j < n2) {
            langkahPerbandingan++;
            if (L[i] >= R[j]) {            
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void main(String[] args) {
        // Nilai variabel ditentukan sendiri (8 elemen)
        int a1 = 38, a2 = 27, a3 = 43, a4 = 3;
        int a5 = 9,  a6 = 82, a7 = 10, a8 = 55;
 
        int[] data = {a1, a2, a3, a4, a5, a6, a7, a8};
 
        System.out.println("Sebelum diurutkan : " + Arrays.toString(data));
 
        mergeSort(data, 0, data.length - 1);
 
        System.out.println("Sesudah (descending): " + Arrays.toString(data));
        System.out.println("Jumlah perbandingan : " + langkahPerbandingan);
    }
}
