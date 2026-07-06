package com.library.ui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import com.library.database.DatabaseConnection;

public class LoginFrame extends JFrame implements ActionListener {

    JLabel title, userLabel, passLabel;
    JTextField txtUser;
    JPasswordField txtPass;
    JButton loginBtn, clearBtn;

    public LoginFrame() {

        // Frame settings
        setTitle("Library Management System - Login");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Title
        title = new JLabel("LIBRARY MANAGEMENT SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(70, 30, 320, 30);
        add(title);

        // Username
        userLabel = new JLabel("Username:");
        userLabel.setBounds(70, 100, 100, 30);
        add(userLabel);

        txtUser = new JTextField();
        txtUser.setBounds(170, 100, 150, 30);
        add(txtUser);

        // Password
        passLabel = new JLabel("Password:");
        passLabel.setBounds(70, 150, 100, 30);
        add(passLabel);

        txtPass = new JPasswordField();
        txtPass.setBounds(170, 150, 150, 30);
        add(txtPass);

        // Login button
        loginBtn = new JButton("Login");
        loginBtn.setBounds(100, 220, 100, 35);
        loginBtn.addActionListener(this);
        add(loginBtn);

        // Clear button
        clearBtn = new JButton("Clear");
        clearBtn.setBounds(220, 220, 100, 35);
        clearBtn.addActionListener(this);
        add(clearBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // Login button
        if (e.getSource() == loginBtn) {

            try {

                String username = txtUser.getText().trim();
                String password =
                        new String(txtPass.getPassword()).trim();

                System.out.println("Username: " + username);
                System.out.println("Password: " + password);

                Connection con =
                        DatabaseConnection.getConnection();

                String sql =
                        "SELECT * FROM users WHERE username=? AND password=?";

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ps.setString(1, username);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    System.out.println("USER FOUND");

                    JOptionPane.showMessageDialog(
                            this,
                            "Login Successful");

                    dispose();

                    new Dashboard();

                } else {

                    System.out.println("USER NOT FOUND");

                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid Username or Password!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }

                con.close();

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        }

        // Clear button
        if (e.getSource() == clearBtn) {

            txtUser.setText("");
            txtPass.setText("");
        }
    }
        // Clear button
       
}
