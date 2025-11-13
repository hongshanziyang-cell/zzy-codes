import java.util.Scanner;
public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入存入的本金(单位：万元)");
        double money = sc.nextDouble();
        double interest = 0;
        if (money<10){
            interest = money*0.015;
        }
        else if (money<50||money>=10){
            interest = money*0.02;
        }
        else if (money<100||money>=50){
            interest = money*0.03;
        }
        else {
            interest = money*0.035;
        }
        double total = money+interest;
        System.out.println("一年后本金加利息为"+total);
    }
}
