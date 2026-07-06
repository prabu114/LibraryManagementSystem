package com.library.ui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ViewBooksFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewBooksFrame() {

        setTitle("View Books");
        setSize(700,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String columns[] = {
                "Book ID",
                "Book Name",
                "Author",
                "Category",
                "Quantity"
        };

        model = new DefaultTableModel(columns,0);

        // Sample data
        model.addRow(new Object[]{101,"Java","James","Programming",10});
        model.addRow(new Object[]{102,"DBMS","Navathe","Database",5});

        table = new JTable(model);

        add(new JScrollPane(table));

        setVisible(true);
    }
}
