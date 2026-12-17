package week04;

//----compiletime polymorphism-----
class Mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class PolymorphismEx {
    public static void main(String[] args) {
        Mat obj = new Mat();
        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(10, 20, 30));
    }
}


/*
------------POLYMORPHISM----------
=>CompileTime Polymorphism(method overloading)
=>RunTime Polymorphism(method overriding)
__________________________________________________



---------------->>>>>>>CompileTime Polymorphism(method overloading)--------------------------
same class
method name should be same
return type should be same
no of parameters should be different
______________________________________________________


---------------->>>>>>RunTime Polymorphism(method overriding)------------------------------------
multiple classes
method name should be same
return type should be same
no of parameters should be same




 */
