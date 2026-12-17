package week04;

class Mallaiah{

    int asset(){
        return 500000;
    }

}
class Gangothri extends Mallaiah{

    int asset(){
        return 600000;
    }
}

public class AssetEx {
    public static void main(String[] args) {

        Mallaiah obj = new Mallaiah();
        System.out.println(obj.asset());

        Gangothri obj1= new Gangothri();
        System.out.println(obj.asset());
    }
}
