package h2;

import java.util.Arrays;

public class H2_main {
    public static void main(String[] args) {
        int n = 4987;
        int digits = -4;
        int[] a = {0, 0, 0, 0, 0, 0, 0, 0, 0};


        int temp = n;
        digits=0;
        if (temp == 0) {
            digits = 1;
        } else {
            while (temp > 0) {
                temp = temp / 10;

                digits++;
            }
        }
        temp = n;
        int index = a.length - 1;

        while (temp > 0) {
            int digit = temp % 10;
            a[index] = digit;
            temp /= 10;
            index--;
        }
        System.out.println(Arrays.toString(a));
        System.out.println("digits: "+digits);

    }
}
