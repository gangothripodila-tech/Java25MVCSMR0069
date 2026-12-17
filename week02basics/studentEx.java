package week02basics;

class Student{
    int id;
    String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class studentEx {
    public static void main(String[] args){
        Student obj=new Student(1,"Gangothri");
        System.out.println(obj.id);
        System.out.println(obj.name);
    }
}
