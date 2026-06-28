package interface3;

public class ClassDataIntermpl2 implements StudentDataInter{

    private Student[] students;
    public ClassDataIntermpl2(Student[] students){
        this.students=students;
    }

    //打印男生与女生各自的信息
    @Override
    public void printAllStudentInfo() {
        int maleCount=0;
        int femaleCount=0;

        for(int i=0; i<students.length; i++){
            Student s = students[i];
            if(s.getSex()=='男'){
                maleCount++;
                System.out.println("男生信息："+s.getName()+" "+s.getSex()+" "+s.getScore());
            }else{
                femaleCount++;
                System.out.println("女生信息："+s.getName()+" "+s.getSex()+" "+s.getScore());
            }
        }
        System.out.println("男生人数是："+maleCount);
        System.out.println("女生人数是："+femaleCount);
    }

    //打印平均分,要求去除最高分与最低分
    @Override
    public void printAverageScore() {
        double sum=0;
        double max=0;
        double min=100;
        for(int i=0; i<students.length; i++){
            Student s = students[i];
            if(s.getScore()>max){
                max=s.getScore();
            }
            if(s.getScore()<min){
                min=s.getScore();
            }
        }
        for(int i=0; i<students.length; i++){
            Student s = students[i];
            sum+=s.getScore();
        }
        System.out.println("平均分是："+(sum-max-min)/(students.length-2));
    }
}
