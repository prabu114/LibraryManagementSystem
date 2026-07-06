package com.library.ui;

import javax.swing.*;
import java.awt.event.*;

public class AddBookFrame extends JFrame implements ActionListener {

    JTextField txtId, txtName, txtAuthor;
    JButton save;

    AddBookFrame() {

        setTitle("Add Book");
        setSize(400,300);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel l1 = new JLabel("Book ID");
        l1.setBounds(50,40,100,30);
        add(l1);

        txtId = new JTextField();
        txtId.setBounds(150,40,150,30);
        add(txtId);

        JLabel l2 = new JLabel("Book Name");
        l2.setBounds(50,90,100,30);
        add(l2);

        txtName = new JTextField();
        txtName.setBounds(150,90,150,30);
        add(txtName);

        JLabel l3 = new JLabel("Author");
        l3.setBounds(50,140,100,30);
        add(l3);

        txtAuthor = new JTextField();
        txtAuthor.setBounds(150,140,150,30);
        add(txtAuthor);

        save = new JButton("Save");
        save.setBounds(130,200,100,30);
        add(save);

        save.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        int id = Integer.parseInt(txtId.getText());
        String name = txtName.getText();
        String author = txtAuthor.getText();

        JOptionPane.showMessageDialog(
                this,
                "Book Added Successfully!\n\n" +
                "Book ID : " + id + "\n" +
                "Book Name : " + name + "\n" +
                "Author : " + author);

        txtId.setText("");
        txtName.setText("");
        txtAuthor.setText("");
    }
}
