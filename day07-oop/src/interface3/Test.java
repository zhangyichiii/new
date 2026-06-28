package interface3;

public class Test {
    public static void main(String [] args){
        Student[] allStudent=new Student[10];
        allStudent[0]=new Student( "张三",'男', 90);
        allStudent[1]=new Student( "李四",'女', 80);
        allStudent[2]=new Student( "王五",'男', 70);
        allStudent[3]=new Student( "赵六",'女', 60);
        allStudent[4]=new Student( "孙七",'男', 80);
        allStudent[5]=new Student( "周八",'女', 90);
        allStudent[6]=new Student( "吴九",'女',80);
        allStudent[7]=new Student("郑十",'男', 70);
        allStudent[8]=new Student( "王十一",'男',80);
        allStudent[9]=new Student( "张十二",'女', 90);

        StudentDataInter cdi=new ClassDataIntermpl2(allStudent);//接口更适合做解耦
        cdi.printAllStudentInfo();
        cdi.printAverageScore();

    }
}
