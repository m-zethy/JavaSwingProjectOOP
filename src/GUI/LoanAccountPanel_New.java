
package GUI;

import ManagementClasses.*;
import DomainClasses.*;

import java.awt.*;
import javax.swing.*;
import java.time.LocalDate;
import java.util.HashMap;

public class LoanAccountPanel_New extends JPanel {

    private JPanel headerPanel;
    private JPanel titlePanel;
    private JPanel searchPanel;
    private JPanel loanAccountListPanel;
    private JPanel footerPanel;

    // Header components
    private JLabel titleLabel;
    private JTextField searchField;
    private JButton searchButton;

    // Loan account list components
    private JScrollPane scrollPane;

    // Account count
    private JLabel accountCountLabel;
    private JButton addAccountButton;

    public LoanAccountManagement loanAccountManagement;
    private LoanAccountCard selectedLoanAccountCard;

    public LoanAccountPanel_New() {

        loanAccountManagement = new LoanAccountManagement();

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
        initializeHeader();
        initializeLoanAccountList();
        initializefooterPanel();
        initializeExistingLoanAccounts();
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

        loanAccountListPanel = new JPanel();

        loanAccountListPanel.setLayout(
            new BoxLayout(loanAccountListPanel, BoxLayout.Y_AXIS)
        );

        footerPanel = new JPanel(new BorderLayout(10, 10));

        titleLabel = new JLabel("Loan Account Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        searchField = new JTextField(20);
        searchField.setToolTipText(
            "Search by loan account ID"
        );

        searchButton = new JButton("Search");

        accountCountLabel = new JLabel("Total Loan Accounts: 0");
        addAccountButton = new JButton("+ Add Loan Account");
    }

    private void initializeHeader() {

        titlePanel.add(titleLabel);

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);
    }

    private void initializeLoanAccountList() {

        scrollPane = new JScrollPane(loanAccountListPanel);

        scrollPane.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        loanAccountListPanel.setBorder(
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        );
    }

    private void initializefooterPanel() {

        footerPanel.add(accountCountLabel, BorderLayout.WEST);
        footerPanel.add(addAccountButton, BorderLayout.EAST);
    }

    private void initializeExistingLoanAccounts() {

        HashMap<Integer, LoanAccountDetails> allLoanAccount =
            loanAccountManagement.getAllLoanAccounts();

        for (LoanAccountDetails loanAccount : allLoanAccount.values()) {

            String loanAccountID =
                String.valueOf(loanAccount.getLoanAccountID());

            addLoanAccountCard(
                "L" + loanAccountID,
                loanAccount.getLoanAccountPrincipalAmount(),
                loanAccount.getLoanAccountDateOfStart().toString(),
                String.valueOf(loanAccount.getLoanAccountBorrowerID()),
                loanAccount.getLoanAccountLoanStatus(),
                loanAccount.getLoanAccountFutureValue()
            );
        }
    }

    private void initializeEvents() {

        addAccountButton.addActionListener(e -> {

            JDialog dialog = new JDialog(
                SwingUtilities.getWindowAncestor(this),
                "Add Loan Account",
                Dialog.ModalityType.APPLICATION_MODAL
            );

            dialog.setSize(700, 600);
            dialog.setLocationRelativeTo(this);

            dialog.add(new AddLoanAccountPanel_New(this));
            dialog.setVisible(true);
        });
    }

    public void createAccount_temp(
        int loanAccountBorrowerID_temp,
        String loanAccountBorrowerName_temp,
        double loanAccountPrincipalAmount_temp,
        String loanAccountInterestType_temp,
        double loanAccountInterestRate_temp,
        double loanAccountTimeNumber_temp,
        String loanAccountTimeType_temp,
        LocalDate loanAccountDateOfStart_temp,
        String loanAccountLoanStatus_temp
    ) {

        // Create loan account and retrieve its generated ID
        int loanAccountID_temp =
            loanAccountManagement.createLoanAccount(
                loanAccountBorrowerID_temp,
                loanAccountBorrowerName_temp,
                loanAccountPrincipalAmount_temp,
                loanAccountInterestType_temp,
                loanAccountInterestRate_temp,
                loanAccountTimeNumber_temp,
                loanAccountTimeType_temp,
                loanAccountDateOfStart_temp,
                loanAccountLoanStatus_temp
            );

        // Save loan account data
        loanAccountManagement.saveLoanAccountFile_temp();

        // Add newly created loan account card
        addLoanAccountCard(
            "L" + loanAccountID_temp,
            loanAccountPrincipalAmount_temp,
            loanAccountManagement.getLoanAccountDate_temp(
                loanAccountID_temp
            ).toString(),
            String.valueOf(loanAccountBorrowerID_temp),
            loanAccountLoanStatus_temp,
            loanAccountManagement.getLoanAccountFV_temp(
                loanAccountID_temp
            )
        );
    }

    // Adds a loan account card to the list
    public void addLoanAccountCard(
        String loanAccountID,
        double principalAmount,
        String date,
        String borrowerID,
        String status,
        double futureValue
    ) {

        LoanAccountCard loanAccountCard = new LoanAccountCard(
            loanAccountID,
            principalAmount,
            date,
            Integer.parseInt(borrowerID),
            status,
            futureValue
        );

        loanAccountListPanel.add(loanAccountCard);
        loanAccountListPanel.add(Box.createVerticalStrut(10));

        updateAccountCount();

        loanAccountListPanel.revalidate();
        loanAccountListPanel.repaint();

        loanAccountCard.setSelectionAction(() -> {
            selectLoanAccountCard(loanAccountCard);
        });
    }

    // Updates the total number of loan account cards
    private void updateAccountCount() {

        int totalLoanAccount = 0;

        for (Component component : loanAccountListPanel.getComponents()) {

            if (component instanceof LoanAccountCard) {
                totalLoanAccount++;
            }
        }

        accountCountLabel.setText(
            "Total Loan Accounts: " + totalLoanAccount
        );
    }

    // Selects one loan account card at a time
    public void selectLoanAccountCard(LoanAccountCard card) {

        if (selectedLoanAccountCard != null) {
            selectedLoanAccountCard.setSelected(false);
        }

        selectedLoanAccountCard = card;

        if (selectedLoanAccountCard != null) {
            selectedLoanAccountCard.setSelected(true);
        }
    }
}
