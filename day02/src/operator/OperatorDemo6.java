package operator;

public class OperatorDemo6 {
    public static void main(String[] args){

        System.out.println(isMatch(180,70,'女'));
        System.out.println(isMatch(180,70,'男'));

        isMatch2();

        isMatch3();

        isMatch4();

    }

    //需求：判断某个人的条件是否满足择偶要求，如果满足返回true，否则返回false
    //输入：name，height, weight,sex
    public static boolean isMatch(int height, int weight, char sex){
        boolean result = height >175&& weight>=60 && weight<80 &&sex=='女';
        return result;
    }

    public static void isMatch2(){
        System.out.println(false^false);//false
        System.out.println(false^true);// true
        System.out.println(true^false);// true
        System.out.println(true^true);// false
    }

    //判断&&与||异或
    public static void isMatch3(){
        System.out.println(false&&false);//false
        System.out.println(false&&true);// false
        System.out.println(true&&false);// false
        System.out.println(true&&true);// true
    }

    public static void isMatch4(){
        System.out.println(false||false);//false
        System.out.println(false||true);// true
        System.out.println(true||false);// true
        System.out.println(true||true);// true
    }
}
