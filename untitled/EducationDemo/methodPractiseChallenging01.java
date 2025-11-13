import java.util.Scanner;

public class methodPractiseChallenging01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1,2,3,4,5,6,7,8};
        /*定义一个数组

         */
        System.out.println("请输入开始的索引");
        int from = sc.nextInt();
        System.out.println("请输入结束的索引");
        int to = sc.nextInt();
        cout(from-1,to-1,arr);

    }
    public static void cout(int from, int to,int[] arr) {
        for (int i = from; i <= to; i++) {
            System.out.print(arr[i]+"  ");
        }
    }
    //创建函数

}
