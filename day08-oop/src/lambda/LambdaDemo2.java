package lambda;


import innerclass3.Student;

import javax.swing.*;
import java.util.Arrays;

public class LambdaDemo2 {

    public static void main(String[] args) {
        test1();
        test2();
    }

    public static void test1() {

        Student[] students = new Student[6];
        students[0] = new Student("张三", 18);
        students[1] = new Student("张三", 17);
        students[2] = new Student("张三", 19);
        students[3] = new Student("张三", 16);
        students[4] = new Student("张三", 15);
        students[5] = new Student("张三", 13);
        for (Student s : students) {
            System.out.println(s.getName() + "---" + s.getAge());
        }

        System.out.println("----------");
//        Arrays.sort(students, new Comparator<Student>() {
//            @Override
//            public int compare(Student o1, Student o2) {
//                return o1.getAge() > o2.getAge() ? 1 : -1;
//            }
//        });
//        Arrays.sort(students, new Comparator<Student>() {
//            @Override
//            public int compare(Student o1, Student o2) {
//                return 0;
//            }
//        });
//        Arrays.sort(students,(Student o1,Student o2)->{
//            return o1.getAge()-o2.getAge();
//        });
//        Arrays.sort(students, (o1,o2)->{
//            return o1.getAge()-o2.getAge();
//        });
        Arrays.sort(students, (o1, o2) -> o1.getAge() - o2.getAge());
        for (Student s : students) {
            System.out.println(s.getName() + "---" + s.getAge());
        }
    }

    public static void test2() {
        JFrame win = new JFrame("登录窗口");
        JPanel panel = new JPanel();
        win.add(panel);
        JButton btn = new JButton("登录");
        win.add(btn);

        win.setSize(300, 200);
        win.setLocationRelativeTo(null);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //点击事件
//        btn.addActionListener(new ActionListener(){
//            @Override
//            public void actionPerformed(ActionEvent e){
//                System.out.println("用户点击了登录按钮");
//            }
//        });
        //简化
        btn.addActionListener(e -> System.out.println("登录成功"));
        win.setVisible(true);

    }
}

