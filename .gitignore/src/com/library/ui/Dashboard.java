package com.library.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame implements ActionListener {

    JButton addBook, viewBook, searchBook,
            issueBook, returnBook,
            history, deleteBook, exit;

    Dashboard() {

        setTitle("Library Management System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Main panel
        JPanel panel = new JPanel();
        panel.setBackground(new Color(240,248,255));
        panel.setLayout(new BorderLayout());

        // Title
        JLabel title = new JLabel(
                "LIBRARY MANAGEMENT SYSTEM",
                SwingConstants.CENTER);

        title.setFont(new Font(
                "Arial",
                Font.BOLD,
                30));

        title.setBorder(
                BorderFactory.createEmptyBorder(
                        30,0,30,0));

        panel.add(title, BorderLayout.NORTH);

        // Button panel
        JPanel buttonPanel = new JPanel();

        buttonPanel.setBackground(
                new Color(240,248,255));

        buttonPanel.setLayout(
                new GridLayout(
                        3,
                        3,
                        30,
                        30));

        addBook = new JButton("Add Book");
        viewBook = new JButton("View Books");
        searchBook = new JButton("Search Book");
        issueBook = new JButton("Issue Book");
        returnBook = new JButton("Return Book");
        history = new JButton("History");
        deleteBook = new JButton("Delete Book");
        exit = new JButton("Exit");

        JButton[] buttons = {
                addBook,
                viewBook,
                searchBook,
                issueBook,
                returnBook,
                history,
                deleteBook,
                exit
        };

        for(JButton btn : buttons) {

            btn.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            16));

            btn.addActionListener(this);

            buttonPanel.add(btn);
        }

        panel.add(buttonPanel,
                BorderLayout.CENTER);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==addBook)
            new AddBookFrame();

        if(e.getSource()==viewBook)
            new ViewBooksFrame();

        if(e.getSource()==searchBook)
            new SearchBookFrame();

        if(e.getSource()==issueBook)
            new IssueBookFrame();

        if(e.getSource()==returnBook)
            new ReturnBookFrame();

        if(e.getSource()==history)
            new HistoryFrame();

        if(e.getSource()==deleteBook)
            new DeleteBookFrame();

        if(e.getSource()==exit)
            System.exit(0);
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}