


public class ShuzhishuDemo {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 101; i <201 ; i++) {
            for (int j = 2; j <i ; j++) {
                if (i%j==0 ) {
                    boolean isPrime = false;
                    break;
                }
                else {
                    boolean isPrime = true;
                    System.out.print(i + "  ");
                    count++;
                    break;
                }


            }


        }
        System.out.println("you" + count +"gezhishu");
    }
}
