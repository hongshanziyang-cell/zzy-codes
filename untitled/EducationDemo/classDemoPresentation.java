import java.util.Scanner;

public class classDemoPresentation {
    public static void main(String[] args) {
        double weight, height;
        double BMi;

        Scanner input = new Scanner(System.in);
        weight = input.nextDouble();
        height = input.nextDouble();
        BMi = weight/(height*height);
        if (BMi<18.5){
            System.out.println("偏瘦");
        } else if (BMi>18.5 && BMi<25) {
            System.out.println("正常");
        }
        else if (BMi>25 && BMi<30){
            System.out.println("超重");
        }
        else {
            System.out.println("肥胖");
        }
    }

}
