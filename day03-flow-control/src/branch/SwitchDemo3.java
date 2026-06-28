package branch;

public class SwitchDemo3 {

    //需求：根据男女性别的不同，推荐不同的书本信息给其看
    public static void main(String[] args) {
        char sex = '男';
        switch (sex) {
            case '男':
                System.out.println("推荐《java从入门到放弃》");
                break;
            case '女':
                System.out.println("推荐《java从入门到放弃》");
                break;
            default:
                System.out.println("请重新输入");
        }
    }
}
