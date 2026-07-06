package com.library.ui;



import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class IssueBookFrame extends JFrame
        implements ActionListener {

    JTextField txtBookId;
    JTextField txtMemberId;

    JButton issue;

    public IssueBookFrame() {

        setTitle("Issue Book");
        setSize(400,300);
        setLayout(new GridLayout(3,2));

        add(new JLabel("Book ID"));

        txtBookId = new JTextField();
        add(txtBookId);

        add(new JLabel("Member ID"));

        txtMemberId = new JTextField();
        add(txtMemberId);

        issue = new JButton("Issue");
        issue.addActionListener(this);
        add(issue);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        JOptionPane.showMessageDialog(
                this,
                "Book Issued Successfully");
    }
}
