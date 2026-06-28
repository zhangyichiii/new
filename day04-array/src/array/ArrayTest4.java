package array;

public class ArrayTest4 {
    public static void main(String[] args) {
        start();
    }

    public static void start(){
        String[] poker =new String[54];
        String[] colors = {"♠","♥","♣","♦"};
        String[] numbers = {"A","2","3","4","5","6","7","8","9","10","J","Q","K"};
        int index = 0;
        for(int i = 0; i < colors.length; i++){
            for(int j = 0; j < numbers.length; j++){
                poker[index++] = numbers[j] + colors[i];
            }
        }

        poker[index] = "小王";
        poker[index+1] = "大王";

        System.out.println("新牌：");
        for(int i =0; i<poker.length; i++){
            System.out.println(poker[i]+"\t");
        }
        System.out.println();

        //Fisher-Yates算法
        for(int i =poker.length; i>=1; i--){
            int j = (int)(Math.random()*i);
            String temp = poker[i-1];
            poker[i-1]=poker[j];
            poker[j]=temp;
        }
        System.out.println("洗牌后：");
        for(int i =0; i<poker.length; i++){
            System.out.println(poker[i]+"\t");
        }
    }
}
