package GUI;

import ManagementClasses.*;
import DomainClasses.*;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.HashMap;

public class BorrowerAccountPanel_New extends JPanel {
    
    private int borrowerAccountsCount = 0;
    
    // Main sections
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
    
    public BorrowerManagement borrowerManagement; 
    private BorrowerCard selectedBorrowerCard;

    public BorrowerAccountPanel_New() {
        
        borrowerManagement = new BorrowerManagement();
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
        initializeHeader();
        initializeBorrowerList();
        initializefooterPanel();
        initializeExistingBorrowers();
        initializeEvents();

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

        titleLabel = new JLabel("Borrower Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        searchField = new JTextField(20);
        searchField.setToolTipText(
            "Search by borrower ID or name"
        );

        searchButton = new JButton("Search");

        accountCountLabel = new JLabel("Total Borrowers: 0");
        addAccountButton = new JButton("+ Add Borrower");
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
    
    private void initializeExistingBorrowers() {
    
        HashMap<Integer, BorrowerDetails> allBorrowers = borrowerManagement.getAllBorrowers();
        borrowerAccountsCount = allBorrowers.size();
        
        for (BorrowerDetails borrower : allBorrowers.values()) {
            
            String borrowerID = String.valueOf(borrower.getBorrowerID());
            
            addBorrowerCard(borrowerID,
                borrower.getBorrowerName(),
                borrower.getBorrowerPhoneNo(),
                borrower.getBorrowerEmailAddress(),
                borrower.getBorrowerAddress(),
                borrower.getBorrowerStatus(),
                1);
        }
    }
    
    private void initializeEvents() {
    
        addAccountButton.addActionListener(e -> {
            
            JDialog dialog = new JDialog(
                SwingUtilities.getWindowAncestor(this),
                "Add borrower Account",
                Dialog.ModalityType.APPLICATION_MODAL);
            
            dialog.setSize(700, 600);
            dialog.setLocationRelativeTo(this);
            
            dialog.add(new AddBorrowerPanel_New(this));
            dialog.setVisible(true);
        });
    }
    
    public void createAccount_temp(
        String borrowerName_temp, 
        int borrowerAge_temp, 
        char borrowerGender_temp, 
        String borrowerAddress_temp, 
        String borrowerPhoneNo_temp,
        String borrowerEmailAddress_temp) {
    
        int borrowerID_temp = borrowerManagement.createBorrowerAccount(
            borrowerName_temp, 
            borrowerAge_temp,
            borrowerGender_temp,
            borrowerAddress_temp,
            borrowerPhoneNo_temp,
            borrowerEmailAddress_temp);
        
        borrowerManagement.saveBorrowerFile_temp();
        
        addBorrowerCard(
            String.valueOf(borrowerID_temp),
            borrowerName_temp,
            borrowerPhoneNo_temp,
            borrowerEmailAddress_temp,
            borrowerAddress_temp,
            borrowerManagement.getBorrowerStatus(borrowerID_temp),
            1);
    }
    
    // Adds a borrower card to the list
    public void addBorrowerCard(
        String borrowerID,
        String fullName,
        String contactNumber,
        String emailAddress,
        String address,
        String status,
        int loanCount
    ) {

        BorrowerCard borrowerCard = new BorrowerCard(
            borrowerID,
            fullName,
            contactNumber,
            emailAddress,
            address,
            status,
            loanCount
        );

        borrowerListPanel.add(borrowerCard);

        borrowerListPanel.add(Box.createVerticalStrut(10));

        updateAccountCount();

        borrowerListPanel.revalidate();
        borrowerListPanel.repaint();
        
        borrowerCard.setSelectionAction(() -> {
            selectBorrowerCard(borrowerCard);
        });
    }

    // Updates the total number of borrower cards
    private void updateAccountCount() {

        int totalBorrowers = 0;

        // Count only BorrowerCard components
        for (Component component : borrowerListPanel.getComponents()) {

            if (component instanceof BorrowerCard) {
                totalBorrowers++;
            }
        }

        accountCountLabel.setText(
            "Total Borrowers: " + totalBorrowers
        );
    }
    
    public void selectBorrowerCard(BorrowerCard card) {

        if (selectedBorrowerCard != null) {
            selectedBorrowerCard.setSelected(false);
        }

        selectedBorrowerCard = card;

        if (selectedBorrowerCard != null) {
            selectedBorrowerCard.setSelected(true);
        }
    }
    
}
