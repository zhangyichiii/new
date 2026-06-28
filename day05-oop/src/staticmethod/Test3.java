package staticmethod;

public class Test3 {
    public static void main(String[] args){
        String code = VerifyCodeUtil.getVerifyCode(6);
        System.out.println(code);
    }
}
