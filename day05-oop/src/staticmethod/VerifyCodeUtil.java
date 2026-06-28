package staticmethod;

public class VerifyCodeUtil {

    private VerifyCodeUtil(){}

    public static String getVerifyCode(int n) {
        String code = "";
        for (int i = 0; i < n; i++) {
            int type = (int ) (Math.random()*3);
            switch (type) {
                case 0:
                    code += (char)(Math.random()*10 + '0');
                    break;
                case 1:
                    code += (char)(Math.random()*26 + 'a');
                    break;
                case 2:
                    code += (char)(Math.random()*26 + 'A');
                    break;
            }
        }
        return code;
    }
}
