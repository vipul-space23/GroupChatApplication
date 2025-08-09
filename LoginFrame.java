package Groupchatapplication;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.sql.*;

public class LoginFrame extends JFrame {
    JTextField usernameField;
    JPasswordField passwordField;
    JLabel photoLabel;
    String photoPath = "";

    public LoginFrame() {
        setTitle("Login / Register");
        setSize(400, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setBounds(0, 0, 400, 500);
        add(tabs);

        // Register Panel
        JPanel registerPanel = new JPanel();
        registerPanel.setLayout(null);
        tabs.add("Register", registerPanel);

        JLabel uLabel = new JLabel("Username:");
        uLabel.setBounds(50, 30, 100, 25);
        registerPanel.add(uLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 30, 180, 25);
        registerPanel.add(usernameField);

        JLabel pLabel = new JLabel("Password:");
        pLabel.setBounds(50, 70, 100, 25);
        registerPanel.add(pLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 70, 180, 25);
        registerPanel.add(passwordField);

        JButton uploadBtn = new JButton("Upload Photo");
        uploadBtn.setBounds(100, 120, 150, 30);
        uploadBtn.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                photoPath = selectedFile.getAbsolutePath();
                ImageIcon icon = new ImageIcon(new ImageIcon(photoPath).getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
                photoLabel.setIcon(icon);
            }
        });
        registerPanel.add(uploadBtn);

        photoLabel = new JLabel();
        photoLabel.setBounds(260, 120, 100, 100);
        registerPanel.add(photoLabel);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(130, 240, 120, 30);
        registerPanel.add(registerBtn);

        registerBtn.addActionListener(e -> {
            String user = usernameField.getText();
            String pass = String.valueOf(passwordField.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(null, "All fields are required!");
                return;
            }

            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement("INSERT INTO users (username, password, photo) VALUES (?, ?, ?)");
                ps.setString(1, user);
                ps.setString(2, pass);
                ps.setString(3, photoPath);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Registered Successfully");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Registration Failed");
            }
        });

        // Login Panel
        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(null);
        tabs.add("Login", loginPanel);

        JLabel userL = new JLabel("Username:");
        userL.setBounds(50, 50, 100, 25);
        loginPanel.add(userL);

        JTextField loginUser = new JTextField();
        loginUser.setBounds(150, 50, 180, 25);
        loginPanel.add(loginUser);

        JLabel passL = new JLabel("Password:");
        passL.setBounds(50, 90, 100, 25);
        loginPanel.add(passL);

        JPasswordField loginPass = new JPasswordField();
        loginPass.setBounds(150, 90, 180, 25);
        loginPanel.add(loginPass);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(130, 140, 120, 30);
        loginPanel.add(loginBtn);

        loginBtn.addActionListener(e -> {
            String uname = loginUser.getText();
            String pwd = String.valueOf(loginPass.getPassword());

            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE username=? AND password=?");
                ps.setString(1, uname);
                ps.setString(2, pwd);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "Login Successful");
                    dispose();
                    new Client(uname);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid credentials");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Login Failed");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginFrame();
    }
}
