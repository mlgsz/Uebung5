package h3;

import java.util.Arrays;

public class H3_main {
    public static void main(String[] args) {
        int[][] einheiten = new int[2][15];

        int[] werte = {50000, 20000, 10000, 5000, 2000, 1000, 500, 200,
                100, 50, 20, 10, 5, 2, 1};

        for (int i = 0; i < werte.length; i++) {
            einheiten[0][i] = werte[i];
        }

        int input = 78589;

        for (int i = 0; i < werte.length; i++) {
            einheiten[1][i] = input / einheiten[0][i];
            input = input % einheiten[0][i];
        }
        System.out.println(Arrays.toString(einheiten[0]));
        System.out.println(Arrays.toString(einheiten[1]));
    }
}