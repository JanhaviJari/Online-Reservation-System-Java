package com.reservation;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

import javax.swing.*;

public class LoginForm extends JFrame implements ActionListener {

    JLabel lblUser, lblPass;
    JTextField txtUser;
    JPasswordField txtPass;
    JButton btnLogin;
    JCheckBox chkShowPassword;
    
    

    public LoginForm() {

        setTitle("Online Reservation System - Login");
        setSize(400,250);
        setLayout(null);
        setLocationRelativeTo(null);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        ImageIcon icon =
                new ImageIcon("train.png");

        setIconImage(
                icon.getImage());
        
        lblUser = new JLabel("Username:");
        lblUser.setBounds(50,50,100,25);
        add(lblUser);

        txtUser = new JTextField();
        txtUser.setBounds(150,50,150,25);
        add(txtUser);

        lblPass = new JLabel("Password:");
        lblPass.setBounds(50,100,100,25);
        add(lblPass);

        txtPass = new JPasswordField();
        txtPass.setBounds(150,100,150,25);
        txtPass.setEchoChar('*');
        add(txtPass);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(140,150,100,30);
        btnLogin.addActionListener(this);
        getRootPane().setDefaultButton(btnLogin);
        add(btnLogin);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String username = txtUser.getText();
        String password = String.valueOf(txtPass.getPassword());
        
        if(username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Username and Password");

            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);
            
         

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

            	JOptionPane.showMessageDialog(
            	        this,
            	        "Login Successful");

            	new ReservationForm();

            	dispose();

            }
            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password");

                txtUser.setText("");
                txtPass.setText("");

                txtUser.requestFocus();
            }
            con.close();

        }
        catch(Exception ex) {
            ex.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new LoginForm();
    }
}