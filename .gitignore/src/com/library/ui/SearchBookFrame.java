package com.library.ui;



import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SearchBookFrame extends JFrame
        implements ActionListener {

    JTextField txtSearch;
    JButton btnSearch;
    JTextArea result;

    public SearchBookFrame() {

        setTitle("Search Book");
        setSize(500,400);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        add(new JLabel("Book Name:"));

        txtSearch = new JTextField(20);
        add(txtSearch);

        btnSearch = new JButton("Search");
        btnSearch.addActionListener(this);
        add(btnSearch);

        result = new JTextArea(10,30);
        add(new JScrollPane(result));

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String book = txtSearch.getText();

        result.setText(
                "Book Found\n\n" +
                "ID : 101\n" +
                "Name : " + book +
                "\nAuthor : James");
    }
}
