package interface3;

public class ClassDataIntermpl1 implements StudentDataInter{

    private Student[] students;
    public ClassDataIntermpl1(Student[] students){
        this.students=students;
    }

    @Override
    public void printAllStudentInfo() {
        System.out.println("所有学生的信息");
        for(int i=0; i<students.length; i++){
            Student s = students[i];
            System.out.println(s.getName()+" "+s.getSex()+" "+s.getScore());
        }
    }

    @Override
    public void printAverageScore() {

        double sum=0;
        for(int i=0; i<students.length; i++){
            Student s = students[i];
            sum+=s.getScore();
        }
        System.out.println("平均分是："+sum/students.length);
    }
}
