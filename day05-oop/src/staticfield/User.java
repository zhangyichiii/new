package staticfield;

public class User {
    public static int count = 0;

    public User(){
        //用一个类中访问静态变量可以省略类名不写
        count++;
    }
}
