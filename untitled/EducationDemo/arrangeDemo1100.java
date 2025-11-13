/*为什么要用数组
*
*
*
*
*
*
*
*
*
* */

import java.util.Scanner;





public class arrangeDemo1100 {

public static void main(String[] args) {
    int data;
    int sum = 0;
    Scanner sc=new Scanner(System.in);

    for (int i = 0; i < 10; i++) {
     data=sc.nextInt();
     sum+=data;
    }
    System.out.println("sum = " + sum);
}
}
