package week04;

class  Tarakdad {

    int Height() {
        return 6;
    }
}

class Tarak extends Tarakdad{

    int Height() {
        return 7;
    }

}
public class InheritanceEx {
    public static void main(String[] args) {

        Tarak obj= new Tarak();
        System.out.println(obj.Height());

    }
}


/*
------------------INHERITANCE:-----------------------

=>acquiring properties & methods from 1 class to another class

total 5

--single
--multilevel
--hierarchial

java doesn't support Multiple & hybrid


 */
