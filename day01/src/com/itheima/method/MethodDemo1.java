package com.itheima.method;

public class MethodDemo1 {

    public static void main(String[] args){
        int sum = getSum(10,20);
        System.out.println("两个整数的和为：" + sum);

        int sum2 = getSum(100,200);
        System.out.println("两个整数的和为：" + sum2);

        printHelloWorld();

        int len = 4;
        String code = getVerifyCode(len);
        System.out.println("验证码为：" + code);
    }

    //定义一个方法，求任意两个整数的和并返回

    public static int getSum(int a, int b) {
        int sum = a + b;
        return sum;
    }

    //需求:打印三行helloworld

    public static void printHelloWorld(){
        System.out.println("HelloWorld");
        System.out.println("HelloWorld");
        System.out.println("HelloWorld");
    }

    //需求：获取一个置顶位数的验证码返回
    //掌握方法的定义格式
    //需要接收数据吗？ 需要接受位数。 int len
    //需要返回数据吗？ 需要返回验证码。 String
    //有参数有返回值的方法

    public static String getVerifyCode(int len){
        String code = "";
        for (int i = 0; i < len; i++) {
            int number = (int)(Math.random() * 10);
            code += number;
        }
        return code;
    }
}
