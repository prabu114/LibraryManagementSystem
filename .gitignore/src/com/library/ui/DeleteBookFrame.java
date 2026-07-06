package com.library.ui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DeleteBookFrame extends JFrame
        implements ActionListener {

    JTextField txtBookId;

    JButton delete;

    public DeleteBookFrame() {

        setTitle("Delete Book");
        setSize(400,250);
        setLayout(new GridLayout(2,2));

        add(new JLabel("Book ID"));

        txtBookId = new JTextField();

        add(txtBookId);

        delete = new JButton("Delete");

        delete.addActionListener(this);

        add(delete);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        JOptionPane.showMessageDialog(
                this,
                "Book Deleted Successfully");
    }
}
