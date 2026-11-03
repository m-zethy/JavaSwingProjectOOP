/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

import java.awt.*;
import javax.swing.*;

/**
 *
 * @author Mohammad Dimalanta
 */
public class PaymentsPanel_New extends JPanel{
    
    private JPanel headerPanel;
    private JPanel titlePanel;
    private JPanel searchPanel;
    private JPanel borrowerListPanel;
    private JPanel footerPanel;

    // Header components
    private JLabel titleLabel;
    private JTextField searchField;
    private JButton searchButton;

    // Borrower list components
    private JScrollPane scrollPane;

    // Account count
    private JLabel accountCountLabel;
    private JButton addAccountButton;
    
    public PaymentsPanel_New() {

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
        initializeHeader();
        initializeBorrowerList();
        initializefooterPanel();

        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);
    }
    
    private void initializeComponents() {

        headerPanel = new JPanel(new BorderLayout(10, 10));

        titlePanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        searchPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );

        borrowerListPanel = new JPanel();

        borrowerListPanel.setLayout(
            new BoxLayout(borrowerListPanel, BoxLayout.Y_AXIS)
        );

        footerPanel = new JPanel(new BorderLayout(10, 10));

        titleLabel = new JLabel("Payment Transaction Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        searchField = new JTextField(20);
        searchField.setToolTipText(
            "Search by transaction ID"
        );

        searchButton = new JButton("Search");

        accountCountLabel = new JLabel("Total Payment Transactions: 0");
        addAccountButton = new JButton("+ Add Transaction");
    }

    private void initializeHeader() {

        titlePanel.add(titleLabel);

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);
    }

    private void initializeBorrowerList() {

        scrollPane = new JScrollPane(borrowerListPanel);

        scrollPane.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        borrowerListPanel.setBorder(
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        );
    }

    private void initializefooterPanel() {

        footerPanel.add(accountCountLabel, BorderLayout.WEST);
        footerPanel.add(addAccountButton, BorderLayout.EAST);
    }
    
}
