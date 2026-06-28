package stringDemo;

public class StringTest2 {
    public static void main(String[] args){
        String code=getCode(4);
        System.out.println(code);
        System.out.println(getCode(6));
    }

    public static String getCode(int n){
        String str="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        String code="";
        for(int i=0; i<n; i++){
            int index=(int)(Math.random()*str.length());
            code+=str.charAt(index);
        }
        return code;
    }
}
