package demo;

public class Test3 {
    public static void main(String[] args) {
        String code = getVerifyCode(6);
        System.out.println(code);
    }

    //目标调用一个方法返回执行位数的验证码，每位只能是数字或者大写字母或者小写字母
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
