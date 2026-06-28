package staticmethod;

public class Student {
    private double score;
    public static void printHelloWorld(){
        System.out.println("HelloWorld");
    }

    public void printPass(){
        System.out.println(score>=60?"通过了":"您挂科了！");
    }

    public void setScore(double score){
        this.score = score;
    }
}
