package com.library.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class HistoryFrame extends JFrame {

    JTable table;

    public HistoryFrame() {

        setTitle("History");
        setSize(700,400);

        String columns[] = {
                "Date",
                "Action",
                "Details"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns,0);

        model.addRow(
                new Object[]{
                        "06-07-2026",
                        "ISSUE",
                        "Java Book Issued"
                });

        model.addRow(
                new Object[]{
                        "06-07-2026",
                        "RETURN",
                        "DBMS Returned"
                });

        table = new JTable(model);

        add(new JScrollPane(table));

        setVisible(true);
    }
}