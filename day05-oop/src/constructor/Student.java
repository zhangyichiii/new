package constructor;

public class Student {

    String name;
    int age;
    char sex;
    //没有构造器时可以使用无参数构造器，存在构造器的时候，必须使用构造器
    public Student(){
        System.out.println("无参数构造器");
    }

    public Student(String n){
        System.out.println("有参数构造器");
    }

    public Student(String name, int age, char sex){
        this.name=name;
        this.age=age;
        this.sex=sex;
    }
}
