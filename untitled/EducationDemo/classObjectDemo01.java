public class classObjectDemo01 {
    public static void main(String[] args) {
        Phone p1 = new Phone();
        //给手机赋值
        p1.brand = "Apple";
        p1.Price = 4999;
        System.out.println(p1.brand+"价格为"+p1.Price);


        //调用方法
        p1.call();

        Phone p2 = new Phone();
        p2.brand = "HUAWEI";
    }
}
