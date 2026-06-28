package interface2;

public class Test {
    public static void main(String[] args) {
        People p = new Student();
        Driver d = new Student();
    }
}

interface Driver{}
interface BoyFriend{}

class People{}
class Student extends People implements Driver, BoyFriend{}

class Teacher extends People implements Driver{}
