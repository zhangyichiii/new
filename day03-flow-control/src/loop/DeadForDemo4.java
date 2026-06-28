package loop;

public class DeadForDemo4 {
    public static void main(String[] args) {
        test();
    }

    public static void test() {

//        for( ; ; ){
//            System.out.println("HelloWorld");
//        }

//        while(true){
//            System.out.println("HelloWorld");
//        }

        do{
            System.out.println("HelloWorld");
        }while(true);
    }
}
