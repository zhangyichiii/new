package innerclass;

public class Outer {
    private int age=100;
    public void run(){}

    public class Inner{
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
            System.out.println(age);
            run();
            System.out.println(this);//自身的对象
            System.out.println(Outer.this);//寄生的对象
        }

        public String getName(){
            return this.name;
        }

        public void setName(String name){
            this.name=name;
        }

    }
}
