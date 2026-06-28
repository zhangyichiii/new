package com.itheima.method;

public class MethodDemo2 {
    public static void main(String[] args){
        printNumber(10);
        printNumber(10.0);
        printNumber(10L);
    }

    //定义一个方法，打印一个整数

    public static void printNumber(int number){
        System.out.println(number);
    }

    //定义一个重载的方法

    public static void printNumber(double number){
        System.out.println(number);
    }

    //定义一个方法，打印一个字符串

    public static void printString(String str){
        System.out.println(str);
    }

    //定义一个重载的方法

    public static void printString(char[] chars){
        System.out.println(chars);
    }

    //需求：发射导弹

    public static void fire(int x, int y){
        System.out.println("发射导弹,坐标：" + x + "," + y);
    }

    public static void fire(double x, double y){
        System.out.println("发射导弹,坐标：" + x + "," + y);
    }
}
