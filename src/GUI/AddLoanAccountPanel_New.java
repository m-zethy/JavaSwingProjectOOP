
package GUI;

import java.awt.*;
import java.text.SimpleDateFormat;
import javax.swing.*;

public class AddLoanAccountPanel_New extends JPanel {

    // Main Sections
    private JPanel headerPanel;
    private JPanel loanDetailsPanel;
    private JPanel footerPanel;

    // Subsections
    private JPanel borrowerPanel;
    private JPanel principalAmountPanel;
    private JPanel interestTypePanel;
    private JPanel interestRatePanel;
    private JPanel timePanel;
    private JPanel datePanel;
    private JPanel loanStatusPanel;

    // Title labels
    private JLabel title;
    private JLabel description;

    // Field labels
    private JLabel borrower;
    private JLabel principalAmount;
    private JLabel interestType;
    private JLabel interestRate;
    private JLabel time;
    private JLabel date;
    private JLabel loanStatus;

    // Input Components
    private JComboBox<String> cboBorrower;
    private JTextField txtPrincipalAmount;
    private JComboBox<String> cboInterestType;
    private JComboBox<String> cboInterestRate;
    private JTextField txtTime;
    private JComboBox<String> cboTimeUnit;
    private JFormattedTextField txtDate;
    private JComboBox<String> cboLoanStatus;

    // Buttons
    private JButton createAccount;
    private JButton cancelCreation;

    public AddLoanAccountPanel_New() {

        setLayout(new BorderLayout(10, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initializeComponents();
        initializeHeader();
        initializeLoanDetails();
        initializeFooter();

        add(headerPanel, BorderLayout.NORTH);
        add(loanDetailsPanel, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private void initializeComponents() {

        // Main Panels
        headerPanel = new JPanel();
        loanDetailsPanel = new JPanel();
        footerPanel = new JPanel();

        // Labels
        borrower = new JLabel("Borrower:");
        principalAmount = new JLabel("Principal Amount:");
        interestType = new JLabel("Interest Type:");
        interestRate = new JLabel("Interest Rate:");
        time = new JLabel("Time:");
        date = new JLabel("Date:");
        loanStatus = new JLabel("Loan Status:");

        // Input Components
        cboBorrower = new JComboBox<>();
        cboBorrower.addItem("Select borrower");

        txtPrincipalAmount = new JTextField(25);

        cboInterestType = new JComboBox<>(
            new String[]{"Select interest type", "Simple Interest", "Compound Interest"}
        );

        cboInterestRate = new JComboBox<>(
            new String[]{"Select interest rate"}
        );

        txtTime = new JTextField(10);

        cboTimeUnit = new JComboBox<>(
            new String[]{"Months", "Weeks", "Years"}
        );

        txtDate = new JFormattedTextField(
            new SimpleDateFormat("MM/dd/yyyy")
        );
        txtDate.setColumns(25);
        txtDate.setValue(new java.util.Date());

        cboLoanStatus = new JComboBox<>(
            new String[]{"Select loan status", "Pending", "Active", "Completed", "Overdue"}
        );

        // Subsection Panels
        borrowerPanel = new JPanel();
        principalAmountPanel = new JPanel();
        interestTypePanel = new JPanel();
        interestRatePanel = new JPanel();
        timePanel = new JPanel();
        datePanel = new JPanel();
        loanStatusPanel = new JPanel();

        // Create Input Rows
        borrowerPanel = createInputRow(borrower, cboBorrower);

        principalAmountPanel = createInputRow(
            principalAmount, txtPrincipalAmount
        );

        interestTypePanel = createInputRow(
            interestType, cboInterestType
        );

        interestRatePanel = createInputRow(
            interestRate, cboInterestRate
        );

        datePanel = createInputRow(date, txtDate);

        loanStatusPanel = createInputRow(
            loanStatus, cboLoanStatus
        );

        // Time Panel
        timePanel.setLayout(new BorderLayout(10, 5));

        time.setPreferredSize(new Dimension(120, 30));

        JPanel timeInputPanel = new JPanel(new GridLayout(1, 2, 10, 0));

        timeInputPanel.add(txtTime);
        timeInputPanel.add(cboTimeUnit);

        timePanel.add(time, BorderLayout.WEST);
        timePanel.add(timeInputPanel, BorderLayout.CENTER);

        timePanel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 55)
        );

        timePanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Buttons
        createAccount = new JButton("Create Account");
        cancelCreation = new JButton("Cancel");
    }

    private JPanel createInputRow(JLabel label, JComponent input) {

        JPanel panel = new JPanel(new BorderLayout(15, 5));

        label.setPreferredSize(new Dimension(200, 30));

        panel.add(label, BorderLayout.WEST);
        panel.add(input, BorderLayout.CENTER);

        panel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 55)
        );

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        return panel;
    }

    private void initializeHeader() {

        headerPanel.setLayout(
            new BoxLayout(headerPanel, BoxLayout.Y_AXIS)
        );

        title = new JLabel("New Loan Account");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        description = new JLabel("Fill in the loan details.");
        description.setFont(new Font("Arial", Font.ITALIC, 15));

        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        headerPanel.add(title);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(description);
    }

    private void initializeLoanDetails() {

        loanDetailsPanel.setLayout(
            new BoxLayout(loanDetailsPanel, BoxLayout.Y_AXIS)
        );

        loanDetailsPanel.add(borrowerPanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(principalAmountPanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(interestTypePanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(interestRatePanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(timePanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(datePanel);
        loanDetailsPanel.add(Box.createVerticalStrut(12));

        loanDetailsPanel.add(loanStatusPanel);
    }

    private void initializeFooter() {

        footerPanel.setLayout(
            new FlowLayout(FlowLayout.RIGHT, 10, 5)
        );

        footerPanel.add(cancelCreation);
        footerPanel.add(createAccount);
    }
}
