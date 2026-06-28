package com.itheima.method;

public class MethodDemo3 {
    //目标：掌握在无返回值的方法中单独使用return结束方法;

    public static void main(String[] args) {
        div( 10, 2);
    }

    //设计一个除法的功能

    public static void div(int a,int b){
        if(b == 0){
            return;
        }
        System.out.println(a/b);
    }
}
