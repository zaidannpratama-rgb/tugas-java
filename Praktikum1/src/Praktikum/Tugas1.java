

import java.util.Arrays;
import java.util.LinkedList;

public class Tugas1 {
    public static void main(String[] args) {
    
       int XX = 05;
       int YY = 93;

        int StrukturBaris = 5;
        String KataBaru = "Mohammad Zaidan";

        int[] empatAngka = {XX, 10, 20, YY};

        String[][] Angka = {
            {String.valueOf(XX), "3", "5"},
            {"14", "19", "20"},
            {"22", "27", String.valueOf(YY)}

        };

        int[][] AngkaInt = new int[Angka.length][Angka[0].length];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                AngkaInt[i][j] = Integer.parseInt(Angka[i][j]);
            }
        }

        LinkedList<Integer> listAngka =
            new LinkedList<>(Arrays.asList(AngkaInt[0][0], AngkaInt[1][1], AngkaInt[2][0]*2, AngkaInt[1][2]*3, AngkaInt[2][2]));

        // Output untuk bukti di laporan
        System.out.println("1. StrukturBaris = " + StrukturBaris);
        System.out.println("2. KataBaru = " + KataBaru);
        System.out.println("3. empatAngka = " + Arrays.toString(empatAngka));
        System.out.println("4. Angka = " + Arrays.deepToString(Angka));
        System.out.println("5. listAngka = " + listAngka);

        
    }
    
}
