package Praktikum2;

import java.util.Arrays;

public class CountingSort {

    public static int[] countingSortDesc(int[] arr) {
        int n = arr.length;
 
     
        int min = arr[0], max = arr[0];
        for (int v : arr) {
            if (v < min) min = v;
            if (v > max) max = v;
        }
        int k = max - min + 1;
 
     
        int[] count = new int[k];
        for (int v : arr) count[v - min]++;
 
       
        for (int i = k - 2; i >= 0; i--) count[i] += count[i + 1];
 
    
        int[] hasil = new int[n];
        for (int j = n - 1; j >= 0; j--) {
            int idx = arr[j] - min;
            hasil[count[idx] - 1] = arr[j];
            count[idx]--;
        }
        return hasil;
    }

    public static void main(String[] args) {
       
        int a1 = 4, a2 = 2, a3 = 2, a4 = 8, a5 = 3;
        int a6 = 3, a7 = 1, a8 = 7, a9 = 5, a10 = 8;
 
        int[] data = {a1, a2, a3, a4, a5, a6, a7, a8, a9, a10};
 
        System.out.println("Sebelum diurutkan : " + Arrays.toString(data));
 
        int[] hasil = countingSortDesc(data);
 
        System.out.println("Sesudah (descending): " + Arrays.toString(hasil));
    }
    
}
