package week02basics;
class bank{
    int amount;
    void deposit(int a){
        this.amount=a;
    }
    void checkbalance(){
        System.out.println(amount);
    }
}
public class bankexample{
    public static void main(String[]args){
        bank obj = new bank();
        obj.deposit(1000);
        obj.checkbalance();
    }
}
