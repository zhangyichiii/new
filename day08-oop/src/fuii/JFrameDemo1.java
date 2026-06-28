package fuii;

import javax.swing.*;
import java.awt.*;

public class JFrameDemo1 {
    public static void main(String[] args){
        JFrame frame=new JFrame("登录窗口");
        frame.setSize(400, 300);//设置窗口大小
        frame.setLocationRelativeTo(null);//设置窗口居中
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//设置窗口默认操作，关闭窗口

        frame.setLayout(new FlowLayout());

        JButton jb=new JButton("登录");
        jb.setBounds(100, 100, 100, 50);//设置按钮位置和宽高

        frame.add(new JButton("Button 1"));
        frame.add(new JButton("Button 2"));
        frame.add(new JButton("Button 3"));
        frame.add(new JButton("Button 4"));

        frame.setVisible(true);
    }
}
