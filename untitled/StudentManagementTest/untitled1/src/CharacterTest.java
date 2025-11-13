import java.util.Random;



public class CharacterTest {
    public static void main(String[] args) {

        /*创建人物对象

         */

        character QiaoFeng = new character("乔峰", 100);
        character Jiumozhi = new character("鸠摩志",100);



       while(true){
           QiaoFeng.attack(Jiumozhi);

           if (Jiumozhi.getHp() <= 0){
               System.out.println(QiaoFeng.getName() + "ko了" + Jiumozhi.getName());
               break;
           }

           Jiumozhi.attack(QiaoFeng);
           if (QiaoFeng.getHp() <= 0){
               System.out.println(Jiumozhi.getName() + "ko了"  + QiaoFeng.getName());
               break;
           }


        }


    }
}
