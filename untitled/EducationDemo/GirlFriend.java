public class GirlFriend {
    private int  age;
    private String name;


    public GirlFriend(){
        System.out.println("看看我执行了吗");
    }

    public void setAge(int age) {
        if (age >0 && age <100) {
            this.age = age;
            System.out.println("录入成功");
        }
        else {
            System.out.println("非法数据");
        }
    }


    public int getAge() {
        return age;
    }

    public void setName(String name) {
        if (name == null || name.length() == 0) {
            System.out.println("您未输入任何名字");
        }
        else {
            this.name = name ;
            System.out.println("录入成功");

        }
    }

    public String getName() {
        return name;
    }

}
