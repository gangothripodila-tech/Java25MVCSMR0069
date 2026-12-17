package week04;
class puli{
    void eat(){
        System.out.println("simply eating");
    }
    void eat(String chicken){
        System.out.println(chicken);
    }
    void eat(int bislery){
        System.out.println(bislery);
    }
}
public class AnimalEx {
    public static void main(String[] args) {
        puli obj = new puli();
        obj.eat();
        obj.eat("suguna chicken");
        obj.eat(100);


    }
}
