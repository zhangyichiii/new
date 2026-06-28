package innerclass3;

import java.util.Arrays;
import java.util.Comparator;

public class Test4 {
    public static void main(String[] args){
        Student[] students= new Student[6];
        students[0]=new Student("张三", 18);
        students[1]=new Student("张三", 17);
        students[2]=new Student("张三", 19);
        students[3]=new Student("张三", 16);
        students[4]=new Student("张三", 15);
        students[5]=new Student("张三", 13);
        for(Student s:students){
            System.out.println(s.getName()+"---"+s.getAge());
        }

        System.out.println("----------");
        Arrays.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return o1.getAge()>o2.getAge()? 1:-1;
            }
        });
        for(Student s:students){
            System.out.println(s.getName()+"---"+s.getAge());
        }
    }
}
