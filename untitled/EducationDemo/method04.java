public class method04 {
    public static void main(String[] args) {
        int graphic1 = square(11,12);
        int graphic2 = square(10,13);
        System.out.println(graphic1>graphic2);

    }
    public static int square(int length,int width){
        int square1=length*width;
        return square1;
    }
}

