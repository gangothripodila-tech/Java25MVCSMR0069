package week05;

class gangothriDad{

    void laddu(){
        System.out.println("gangothriDad won");
    }
}
class gangothri extends  gangothriDad{
    void laddu(){
        System.out.println("gangothri won");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }

}
public class RuntimeEx {
    public static void main(String[] args) {

//        gangothri obj1=new gangothri();
//        gangothriDad obj2=new gangothriDad();

        gangothriDad obj1=new gangothri();
        obj1.laddu();
        gangothri obj=new gangothri();
        obj.jumka();
    }
}


/*
gangothriDad obj = new gangothri();
reference           actual object
 */
