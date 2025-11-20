package h1;

import java.util.Arrays;

public class H1_main {
    public static void main(String[] args) {
        int[] myArray = {5, 6, 7, 10};
//Variante 1 mit while-Schleife
        int left = 0;
        int right = myArray.length - 1;

        while (left < right) {
            int temp = myArray[left];
            myArray[left] = myArray[right];
            myArray[right] = temp;

            left++;
            right--;
        }
            //Variante 2 ohne Schleife
//        int temp1 = myArray[1];
//        int temp2 = myArray[0];
//
//        myArray[0] = myArray[3];
//        myArray[1] = myArray[2];
//        myArray[2] = temp1;
//        myArray[3] = temp2;

            System.out.println(Arrays.toString(myArray));
        }
    }
