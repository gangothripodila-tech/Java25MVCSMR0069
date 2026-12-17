package week05;

class sherni{
    void eatingGame(){
        System.out.println("sherni won");
    }
}
class PuliBidda extends sherni{
    void eatingGame(){
        System.out.println("PuliBidda won");
    }
}
class PuliChinnaBidda extends PuliBidda{
    void eatingGame(){
        System.out.println("PuliChinnaBidda won");
    }
    void ludogame(){
        System.out.println("PuliChinnaBidda won");
    }
}
public class TigerFamily {
    public static void main(String[] args) {

        sherni obj=new PuliBidda();
        obj.eatingGame();
        sherni obj1=new PuliChinnaBidda();
        obj1.eatingGame();
        sherni obj2=new sherni();
        obj2.eatingGame();
        PuliChinnaBidda obj3=new PuliChinnaBidda();
        obj3.ludogame();

    }
}
