package demo;

public class Test   {
    public static void main(String[] args) {
        JD[] jds=new JD[4];
        jds[0]=new TV("电视", true);
        jds[1]=new WashMachine("洗衣机", true);
        jds[2]=new Lamp("灯泡", true);
        jds[3]=new Air("空调", true);

        SmartHomeControl smartHomeControl=new SmartHomeControl();
        smartHomeControl.control(jds[0]);
    }
}
