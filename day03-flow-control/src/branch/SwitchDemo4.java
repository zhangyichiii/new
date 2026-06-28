package branch;

public class SwitchDemo4 {
    public static void main(String[] args) {
        test1();

        test3();
    }

    //表达式类型只能是byte、short、char、int,jdk5开始支持枚举类型，jdk7开始支持字符串类型，不支持float、double、long
    public static void test1(){
        int a=1;
        switch(a){
            case 1:
                System.out.println("1");
                break;
            case 2:
                System.out.println("2");
                break;
            default:
                System.out.println("没有匹配的");
                break;
        }
    }
    //case给出的值不允许重复，且只能是字面量不能是变量
//    public static void test2(){
//        int a=1;
//        switch(a){
//            case 1:
//                System.out.println("1");
//                break;
//            case 1:
//                System.out.println("2");
//                break;
//            default:
//                System.out.println("没有匹配的");
//                break;
//        }
//    }

    //正常写switch的时候不要忘记写break，否则会出现穿透现象
    public static void test3(){
        int a=1;
        switch(a){
            case 1:
                System.out.println("1");
            case 2:
                System.out.println("2");
                break;
            default:
                System.out.println("没有匹配的");
                break;
        }
    }
}
