package com.itheima.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginUI extends JFrame{
    private JPanel panel;
    private JLabel lblUsername;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton loginButton;
    private JButton registerButton;
    private JLabel lblPassword;


    public LoginUI() {
        super("登录界面");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400, 400);
        this.setLocationRelativeTo(null);

        createAndShowGUI();
    }

    private void createAndShowGUI(){
        // 创建面板
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 240, 240));

        // 设置字体和颜色
        Font customFont = new Font("楷体", Font.BOLD, 18);
        Color primaryColor = new Color(66, 135, 245);
        Color secondaryColor = new Color(204, 204, 204); // 更浅的颜色用于注册按钮

        // 用户名标签
        lblUsername = new JLabel("用户名：");
        lblUsername.setFont(customFont);
        lblUsername.setBounds(50, 80, 100, 30);
        panel.add(lblUsername);

        // 用户名输入框
        txtUsername = new JTextField();
        txtUsername.setBounds(150, 80, 180, 30);
        panel.add(txtUsername);

        // 密码标签
        lblPassword = new JLabel("密　码：");
        lblPassword.setFont(customFont);
        lblPassword.setBounds(50, 140, 100, 30);
        panel.add(lblPassword);

        // 密码输入框
        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 140, 180, 30);
        panel.add(txtPassword);

        // 登录按钮
        loginButton = new JButton("登录");
        loginButton.setFont(customFont);
        loginButton.setBounds(80, 220, 100, 35);
        loginButton.setBackground(primaryColor);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        panel.add(loginButton);

        // 注册按钮
        registerButton = new JButton("注册");
        registerButton.setFont(customFont);
        registerButton.setBounds(220, 220, 100, 35);
        registerButton.setBackground(secondaryColor);
        registerButton.setFocusPainted(false);
        panel.add(registerButton);

        // 登录按钮事件
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = txtUsername.getText().trim();
                String password = new String(txtPassword.getPassword()).trim();

                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(LoginUI.this, "用户名或密码不能为空！", "提示", JOptionPane.WARNING_MESSAGE);
                } else {
                    // 模拟登录验证
                    if ("admin".equals(username) && "123456".equals(password)) {
                        JOptionPane.showMessageDialog(LoginUI.this, "登录成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(LoginUI.this, "用户名或密码错误！", "错误", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        // 注册按钮事件（预留）
        registerButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(LoginUI.this, "跳转到注册界面", "提示", JOptionPane.INFORMATION_MESSAGE);
        });

        // 添加面板到窗口（与截图一致用this）
        this.add(panel);
        this.setVisible(true);
    }

    // 主方法，程序入口
    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginUI::new);
    }
}