package array;

import java.util.Random;

public class ArrayTest6 {
    public static void main(String[] args) {
        //目标：完成数字华容道的初始化和随机乱序
        start(4);

    }

    public static void start(int n){
        int [][] arr=new int[n][n];

        int count=1;
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                arr[i][j]=count++;
            }
        }

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                System.out.println(arr[i][j]+ "\t");
            }
        }
        System.out.println();
        printArray(arr);

    }

    public static void printArray(int[][] arr){
        int [] arr1=new int[arr.length*arr[0].length];
        for(int i=0; i<arr1.length; i++){
            arr1[i]=arr[i/arr[0].length][i%arr[0].length];
        }
        for(int i=arr1.length-1; i>0; i--){
            Random rand = new Random();
            int num = rand.nextInt(i+1);
            int temp= arr1[i];
            arr1[i]=arr1[num];
            arr1[num]=temp;
        }
        for(int i=0; i<arr1.length; i++){
            System.out.println(arr1[i]);
        }
    }
}
