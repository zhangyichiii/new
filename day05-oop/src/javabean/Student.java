package javabean;

public class Student {
    private String name;
    private int age;
    private double cinese;
    private double math;

    //提供一个无参构造器

    public Student() {
    }


    //提供一个有参数的构造器

    public Student(double math, double cinese, int age, String name) {
        this.math = math;
        this.cinese = cinese;
        this.age = age;
        this.name = name;
    }

    //generate ---> getter and setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getCinese() {
        return cinese;
    }

    public void setCinese(double cinese) {
        this.cinese = cinese;
    }

    public double getMath() {
        return math;
    }

    public void setMath(double math) {
        this.math = math;
    }
}
