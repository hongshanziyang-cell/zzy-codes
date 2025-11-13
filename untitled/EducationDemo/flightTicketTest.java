import java.util.Scanner;//键盘录入



public class flightTicketTest {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.println("请输入您乘坐经济舱(0)还是头等舱(1)");
        int seat = sc.nextInt();
        System.out.println("请输入您的月份");
       int month = sc.nextInt();
        System.out.println("请输入您的票价");
        int money =  sc.nextInt();
       int seasons = 0;
       switch (month) {
           case 1 :
              seasons = 0;
           case 2 :
               seasons  = 0;
           case 3 :
               seasons  = 0;
           case 4 :
               seasons = 0;
               break;
           case 5 :
               seasons = 1;
           case 6 :
               seasons = 1;
           case 7 :
               seasons = 1;
           case 8 :
               seasons = 1;
           case 9 :
               seasons = 1;
           case 10 :
               seasons = 1;
               break;
           case 11:
               seasons = 0;
           case 12:
               seasons = 0;
       }
       if (seasons == 1 && seat == 1){
           double totalMoney = money*0.85;
           System.out.println("您的机票价格为"+totalMoney+"元");
       }
        if (seasons == 1 && seat == 0){
            double totalMoney = money*0.9;
            System.out.println("您的机票价格为"+totalMoney+"元");
        }
        if (seasons == 0 && seat == 1){
            double totalMoney = money*0.7;
            System.out.println("您的机票价格为"+totalMoney+"元");
        }
        if (seasons == 0 &&seat == 0){
            double totalMoney = money*6.5;
            System.out.println("您的机票价格为"+totalMoney+"元");
        }
    }
}
