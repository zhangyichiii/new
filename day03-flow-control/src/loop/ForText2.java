package loop;

public class ForText2 {
    public static void main(String[] args){
        int s=sum(10);
        System.out.println(s);
    }

    public static int sum(int n){
        int num=0;
        for(int i=1; i<n;i++){
            num+=i;
        }
        return num;
    }
}
