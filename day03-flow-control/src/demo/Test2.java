package demo;

import java.util.Random;
import java.util.Scanner;

public class Test2 {
    public static void main(String[] args){
        guess();
    }

    public static void guess(){
        Random r=new Random();
        int luckNumber =(int)(Math.random()*100)+1;

        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("请输入数字：");
            int guessNumber=sc.nextInt();
            if(guessNumber==luckNumber){
                System.out.println("恭喜你猜对了！");
                break;
            }
            else if(guessNumber>luckNumber){
                System.out.println("你猜的数字太大了！");
            }
            else{
                System.out.println("你猜的数字太小了！");
            }
        }
    }
}
