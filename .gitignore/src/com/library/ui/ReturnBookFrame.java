package com.library.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ReturnBookFrame extends JFrame
        implements ActionListener {

    JTextField txtBookId;

    JButton returnBtn;

    public ReturnBookFrame() {

        setTitle("Return Book");
        setSize(400,250);
        setLayout(new GridLayout(2,2));

        add(new JLabel("Book ID"));

        txtBookId = new JTextField();
        add(txtBookId);

        returnBtn = new JButton("Return");

        returnBtn.addActionListener(this);

        add(returnBtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        JOptionPane.showMessageDialog(
                this,
                "Book Returned Successfully");
    }
}
