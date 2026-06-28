//package innerclass3;
//
//public class Test2 {
//    public static void main(String[] args) {
//        start(new Swim(){
//            @Override
//            public void swimming() {
//                System.out.println("匿名内部类会游泳");
//            }
//        });
//        System.out.println("----------");
//        start(new Swim(){
//            @Override
//            public void swimming() {
//                System.out.println("匿名内部类会游泳");
//            }
//        });
//    }
//    public static void start(Swim s){
//        s.swimming();
//    }
//}
//
//class Teacher implements Swim{
//    @Override
//    public void swimming() {
//        System.out.println("老师会游泳");
//    }
//}
//
//class Student implements Swim{
//    @Override
//    public void swimming() {
//        System.out.println("学生会游泳");
//    }
//}
//
//interface Swim{
//    void swimming();
//}