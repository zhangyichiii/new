package array;

public class ArrayDemo3 {
    public static void main(String[] args) {
        int [] scores={15, 9000, 1000, 5000, 2000, -5};
        getMax(scores);
    }

    public static void getMax(int[] arr){
        int max= arr[0];
        int min=arr[0];
        int all=arr[0];
        for(int i=1; i<arr.length; i++){

            //空间换时间 arr[i]寻找一次
            int data=arr[i];
            if(data>max){
                max=data;
            }

            //arr[i]寻找两次
//            if(arr[i]>max){
//                max=arr[i];
//            }

            if(data<min){
                min=data;
            }

            all+=data;
        }
        System.out.println("平均分：" + (all)/arr.length);
        System.out.println("最低分：" + min);
        System.out.println("最高分：" + max);
    }
}
