package branch;

public class ifDemo1 {
    public static void main(String[] args){
        test1();
    }

    public static void test1(){
        int age =10;
        if(age>18){
            System.out.println("可以投票");
        }
        else{
            System.out.println("不可以投票");
        }
    }
}
