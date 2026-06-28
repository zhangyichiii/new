package enumdemo;

public class Test2 {
    public static void main(String[] args){
//        move(Constant.UP);
        move(Direction.LEFT);
    }

    public static void move(Direction direction){
        switch (direction) {//枚举switch可省略
            case UP:
                System.out.println("向上移动");
                break;
            case DOWN:
                System.out.println("向下移动");
                break;
            case LEFT:
                System.out.println("向左移动");
                break;
            case RIGHT:
                System.out.println("向右移动");
                break;
            default:
                System.out.println("无效的移动方向");
        }
    }
}
