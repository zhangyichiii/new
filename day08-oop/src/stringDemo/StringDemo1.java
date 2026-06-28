package stringDemo;

import java.util.Scanner;

public class StringDemo1 {
    public static void main(String[] args){
        //直接创建字符串对象
        String s1="hello the world";
        System.out.println(s1.toString());
        System.out.println(s1.length());

        //通过构造器初始化对象
        String s2=new String();
        System.out.println(s2);//""空字符串

        String s3=new String("hello the world");
        System.out.println(s3);

        char[] chars={'h','e','l','l','o'};
        String s4=new String(chars);
        System.out.println(s4);

        byte[] bytes={97, 98, 99, 65, 66, 67};
        String s5=new String (bytes);
        System.out.println(s5);

        System.out.println("==================");

        String t1="abc";
        String t2="abc";
        System.out.println(t1==t2);

        String t3=new String("abc");
        String t4=new String("abc");
        System.out.println(t3==t4);

        System.out.println("=================");
        String okLoginName="admin";
        System.out.println("请输入你的登录名称");
        Scanner sc =new Scanner(System.in);
        String loginName=sc.next();
        if(okLoginName.equals(loginName)){
            System.out.println("登录成功");
        }
        else{
            System.out.println("登录失败");
        }
        System.out.println("=============");
        System.out.println("请使用手机号码登录");
        String phone=sc.next();

        System.out.println("系统显示以下手机号进入：");
        String newPhone=phone.substring(0,3)+"****"+phone.substring(7);
        System.out.println(newPhone);
    }
}
