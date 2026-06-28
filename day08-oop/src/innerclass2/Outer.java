package innerclass2;

public class Outer {
    public static String schoolName;
    public static class Inner{
        private String name;
        public Inner(){
            System.out.println("Inner无参构造方法");
        }
        public Inner(String name){
            System.out.println("Inner有参构造方法");
            this.name=name;
        }
        public void show(){
            System.out.println("show方法");
        }
    }
}
