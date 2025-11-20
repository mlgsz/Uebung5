package h2;

import java.util.Arrays;

public class H2_main {
    public static void main(String[] args) {
int n=7854;
int digits=78;
int [] a= {0,0,0,0,0,0,0,0,0};

//Anzahl der Ziffern, aus denen n besteht berechen
// speicher die anzahl der ziffern in digits
// speicher jede ziffer von n in einer eigenen zelle von a, von links nach rechts aufsteigend
// k<9 ziffern in n, haben die linken zellen 9-k den wert 0

        int temp =n;
        if (temp ==0) {
            digits = 1;
        } else {
            while (temp >0) {
                temp =temp/10;

                digits++;
            }
        }
        temp=n;
        int index = a.length -1;

 while (temp>0) {
     int digit = temp % 10;
     a[index] = digit;

     temp /=10;
     index--;
 }
 System.out.println(Arrays.toString(a));

    }
}
