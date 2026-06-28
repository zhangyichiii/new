package innerclass;

public class InnerClassDemo1 {
    public static void main(String[] args) {
        Outer.Inner inner = new Outer().new Inner();
        inner.show();
        inner.setName("张三");
        People.Heart heart=new People().new Heart();
        heart.show();
    }
}

class People{
    private int heartBeat=100;
    public class Heart{
        private int heartBeat=80;
        public void show(){
            int heartBeat=200;
            System.out.println("show方法");
            System.out.println(heartBeat);
            System.out.println(this.heartBeat);
            System.out.println(People.this.heartBeat);
        }
    }
}