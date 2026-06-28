package array;

public class ArrayDemo5 {
    public static void main(String[] args) {
        String[][] arr = {
                {"张三", "张三丰", "张无忌"},
                {"王五", "王小五", "王小二"},
                {"赵六", "赵六六", "赵小六"}
        };

        String[] names= arr[1];
        for(int i=0; i<names.length; i++){
            System.out.println(names[i]);
        }

        System.out.println(arr[1][1]);
        System.out.println(arr[2][2]);

        System.out.println(arr.length);

        int[][] arr1=new int[3][5];
        printArray2();
    }
    public static void printArray2(){
        String[][] arr = {
                {"张三", "张三丰", "张无忌"},
                {"王五", "王小五", "王小二"},
                {"赵六", "赵六六", "赵小六"}
        };
//        System.out.println( arr);
//        for(int i=0; i<arr.length; i++){
//            String[] names= arr[i];
//            for(int j=0; i<names.length; j++){
//                System.out.println(names[j]+ "t");
//            }
//            System.out.println();
//        }
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                System.out.println(arr[i][j]+ "\t");
            }
            System.out.println();
        }
    }
}
