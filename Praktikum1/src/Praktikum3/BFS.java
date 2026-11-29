package Praktikum3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

/**
 * Pencarian angka n pada graf 8 node (a1 - a8)
 * menggunakan algoritma Breadth-First Search (BFS).
 */
public class BFS {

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

    // Menampilkan isi antrian dari depan ke belakang
    static String isiAntrian(Queue<Integer> antrian) {
        StringBuilder sb = new StringBuilder("[");
        boolean pertama = true;
        for (int u : antrian) {
            if (!pertama) {
                sb.append(", ");
            }
            sb.append(NAMA[u]);
            pertama = false;
        }
        return sb.append("]").toString();
    }

    static void cari(int n) {
        int jumlah = NAMA.length;
        boolean[] terlihat = new boolean[jumlah];   // sudah masuk antrian
        int[] induk = new int[jumlah];              // node penemu
        int[] level = new int[jumlah];              // jarak dari a1
        Arrays.fill(induk, -1);

        Queue<Integer> antrian = new ArrayDeque<>();
        terlihat[0] = true;
        antrian.add(0);
        int langkah = 0;

        System.out.println("Mencari angka n = " + n + " dengan BFS mulai dari a1");
        System.out.println(GARIS);
        System.out.println("Antrian awal: " + isiAntrian(antrian));

        while (!antrian.isEmpty()) {
            int u = antrian.poll();     // ambil node paling depan
            langkah++;
            System.out.println("Langkah " + langkah + ": ambil " + NAMA[u]
                    + " (nilai " + NILAI[u] + ", level " + level[u] + ")");

            if (NILAI[u] == n) {
                System.out.println("          " + NILAI[u] + " == " + n
                        + " -> DITEMUKAN, pencarian berhenti");
                System.out.println(GARIS);
                System.out.println("HASIL: angka " + n + " DITEMUKAN pada node "
                        + NAMA[u] + " setelah " + langkah
                        + " node diproses (level " + level[u] + ").");
                List<String> jalur = new ArrayList<>();
                for (int x = u; x != -1; x = induk[x]) {
                    jalur.add(NAMA[x]);
                }
                Collections.reverse(jalur);
                System.out.println("Jalur terpendek: " + String.join(" -> ", jalur));
                System.out.println();
                return;
            }
            System.out.println("          " + NILAI[u] + " != " + n
                    + " -> masukkan tetangga yang belum terlihat");

            StringBuilder baru = new StringBuilder();
            for (int v : tetangga.get(u)) {
                if (!terlihat[v]) {
                    terlihat[v] = true;
                    induk[v] = u;
                    level[v] = level[u] + 1;
                    antrian.add(v);
                    baru.append(NAMA[v]).append(" ");
                }
            }
            System.out.println("          masuk antrian : "
                    + (baru.length() == 0 ? "(tidak ada)" : baru.toString().trim()));
            System.out.println("          antrian       : " + isiAntrian(antrian));
        }

        System.out.println(GARIS);
        System.out.println("HASIL: angka " + n + " TIDAK ditemukan; "
                + langkah + " node diproses.");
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
            cari(Integer.parseInt(args[0]));   // contoh: java BFS 31
        } else {
            cari(93);   // angka yang ada pada graf
            cari(93);   // angka yang tidak ada pada graf
        }
    }
}
