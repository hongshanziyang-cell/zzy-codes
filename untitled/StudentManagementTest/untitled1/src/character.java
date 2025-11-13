import javax.management.relation.Role;
import java.util.Random;





public class character {
    private String name;
    private int Hp;
    private char gender;
    private String face;

    String[] boyface = {"1111","3111","1311","1131","1113"};
    String[] girlface = {"2222","2111","11111,"};

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public String getFace() {
        return face;
    }

    public void setFace(String face) {
        this.face = face;
    }

    public character(){
        System.out.println(name);
        System.out.println(Hp);
    }


    public character(String name, int Hp) {
        this.name = name;
        this.Hp = Hp;
    }


   public  String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getHp() {
        return Hp;
    }
    public void setHp(int Hp) {
        this.Hp = Hp;
    }

    public void attack(character role){
        //计算造成的伤害
        Random r = new Random();
        int hurt = r.nextInt(20)+1;

        int remainBlood = role.getHp() - hurt;

        role.setHp(remainBlood);

        System.out.println(this.getName()+"举起拳头打了"+role.getName()+"一下，并造成了"+hurt + "点伤害"+ role.getHp() + "还剩下" + remainBlood + "点生命值");


    }






}
