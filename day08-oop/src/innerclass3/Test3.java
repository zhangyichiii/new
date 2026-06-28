package innerclass3;

import javax.swing.*;

public class Test3 {
    public static void main(String[] args){
        JFrame win =new JFrame("登录窗口");
        JPanel panel = new JPanel();
        win.add(panel);
        JButton btn=new JButton("登录");
        win.add(btn);

        win.setSize(300, 200);
        win.setLocationRelativeTo(null);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //点击事件
//        btn.addActionListener(new ActionListener(){
//            @Override
//            public void actionPerformed(ActionEvent e){
//                System.out.println("用户点击了登录按钮");
//            }
//        });
        //简化
        btn.addActionListener(e -> System.out.println("登录成功"));
        win.setVisible(true);

    }
}

//class ClickListener implements ActionListener{
//    public void actionPerformed(ActionEvent e){
//        System.out.println("用户点击了登录按钮");
//    }
//}
