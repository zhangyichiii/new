package code;

import java.util.Arrays;

public class CodeDemo1 {
    public static String schoolName;
    public static String[] cards=new String[54];
    static {//静态代码块
        System.out.println("静态代码块");
        schoolName = "黑马";
        cards[0]="大王";
        cards[1]="小王";
        for(int i=1;i<=13;i++){
            cards[i+1]="♥"+i;
            cards[i+14]="♠"+i;
            cards[i+27]="♣"+i;
            cards[i+40]="♦"+i;
        }
    }
    public static void main(String[] args){
        System.out.println("main方法");
        System.out.println(schoolName);
        System.out.println(Arrays.toString(cards));
    }


}
