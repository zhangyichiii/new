package demo;

public class SmartHomeControl {
    public void control(JD jd){
        System.out.println("开始您的操作...");
        System.out.println(jd.getName()+"状态目前是:"+(jd.isStatus()?"开着":"关着"));
        jd.press();
        System.out.println(jd.getName()+"状态目前是:"+(jd.isStatus()?"开着":"关着"));
    }
}
