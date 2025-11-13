import java.util.Scanner;

public class GirlFriendTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GirlFriend girlFriend = new GirlFriend();
        System.out.println("请输入女朋友的年龄");
        int age = sc.nextInt();
        girlFriend.setAge(age);
        System.out.println("请输入女朋友名字");
        String name = sc.next();
        girlFriend.setName(name);
    }


}
