package Praktikum3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/**
 * Pencarian angka n pada graf 8 node (a1 - a8)
 * menggunakan algoritma Depth-First Search (DFS).
 */
public class DFS {

    // ----- Data graf -----------------------------------------------------
    static final String[] NAMA = {"a1", "a2", "a3", "a4", "a5", "a6", "a7", "a8"};
    static final int[] NILAI = {12, 42, 7, 63, 31, 58, 20, 93};

    // Sisi tak berarah (pasangan indeks node):
    // a1-a2, a1-a3, a2-a4, a2-a5, a3-a6, a3-a7, a4-a8, a5-a8, a6-a8
    static final int[][] SISI = {
        {0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 5}, {2, 6}, {3, 7}, {4, 7}, {5, 7}
    };

    static final String GARIS = "---------------------------------------------------";
    static final List<List<Integer>> tetangga = new ArrayList<>();
    static boolean[] dikunjungi;
    static Deque<Integer> tumpukan;   // jalur DFS yang sedang ditelusuri
    static int langkah;

    // Membangun daftar ketetanggaan dari array SISI
    static void bangunGraf() {
        for (int i = 0; i < NAMA.length; i++) {
            tetangga.add(new ArrayList<>());
        }
        for (int[] s : SISI) {
            tetangga.get(s[0]).add(s[1]);
            tetangga.get(s[1]).add(s[0]);
        }
        for (List<Integer> daftar : tetangga) {
            Collections.sort(daftar);   // urutan kunjungan jadi pasti
        }
    }

    // Menampilkan isi tumpukan dari dasar ke puncak
    static String isiTumpukan() {
        StringBuilder sb = new StringBuilder("[");
        Iterator<Integer> it = tumpukan.descendingIterator();
        while (it.hasNext()) {
            sb.append(NAMA[it.next()]);
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        return sb.append("]").toString();
    }

    // DFS rekursif; mengembalikan true jika angka n ditemukan
    static boolean dfs(int u, int n) {
        dikunjungi[u] = true;
        tumpukan.push(u);
        langkah++;
        System.out.println("Langkah " + langkah + ": kunjungi " + NAMA[u]
                + " (nilai " + NILAI[u] + ")  stack = " + isiTumpukan());

        if (NILAI[u] == n) {
            System.out.println("          " + NILAI[u] + " == " + n
                    + " -> DITEMUKAN, pencarian berhenti");
            return true;
        }
        System.out.println("          " + NILAI[u] + " != " + n
                + " -> lanjut ke tetangga yang belum dikunjungi");

        for (int v : tetangga.get(u)) {
            if (!dikunjungi[v]) {
                if (dfs(v, n)) {
                    return true;
                }
            }
        }

        // semua tetangga sudah dikunjungi -> mundur (backtrack)
        tumpukan.pop();
        System.out.println("          backtrack dari " + NAMA[u]
                + "  stack = " + isiTumpukan());
        return false;
    }

    static void cari(int n) {
        dikunjungi = new boolean[NAMA.length];
        tumpukan = new ArrayDeque<>();
        langkah = 0;

        System.out.println("Mencari angka n = " + n + " dengan DFS mulai dari a1");
        System.out.println(GARIS);
        boolean ketemu = dfs(0, n);
        System.out.println(GARIS);
        if (ketemu) {
            String jalur = isiTumpukan().replace("[", "").replace("]", "")
                    .replace(", ", " -> ");
            System.out.println("HASIL: angka " + n + " DITEMUKAN pada node "
                    + NAMA[tumpukan.peek()] + " setelah " + langkah
                    + " node dikunjungi.");
            System.out.println("Jalur DFS: " + jalur);
        } else {
            System.out.println("HASIL: angka " + n + " TIDAK ditemukan; "
                    + langkah + " node dikunjungi.");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        bangunGraf();

        System.out.println("DAFTAR KETETANGGAAN GRAF");
        for (int i = 0; i < NAMA.length; i++) {
            StringBuilder sb = new StringBuilder();
            for (int v : tetangga.get(i)) {
                sb.append(NAMA[v]).append(" ");
            }
            System.out.println(NAMA[i] + " (nilai " + NILAI[i] + ") : "
                    + sb.toString().trim());
        }
        System.out.println();

        if (args.length > 0) {
            cari(Integer.parseInt(args[0]));   // contoh: java DFS 31
        } else {
            cari(93);   // angka yang ada pada graf
            cari(93);   // angka yang tidak ada pada graf
        }
    }
}