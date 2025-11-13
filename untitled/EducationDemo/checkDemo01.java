import java.util.Random;


public class checkDemo01 {
    public static void main(String[] args) {
        //将大小写字母都放到数组里面
        char[] chs = new char[52];
        for (int i = 0; i < chs.length ; i++) {
            if (i<25){
                //添加小写字母
                chs[i]=(char)(i+97);
            }
            else{
                //添加大写字母
                chs[i]=(char)(i+65 - 26);

            }
        }

        //随机四次
        Random random = new Random();
        String result = "";
        for (int i = 0; i < 4; i++) {
            int randomdex = random.nextInt(chs.length);
            result = result + chs[randomdex];
        }

        int num = random.nextInt(10);

        System.out.println(result+num);




    }
}
