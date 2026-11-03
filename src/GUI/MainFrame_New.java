package GUI;

import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;

public class MainFrame_New extends JFrame {
    
    private JTabbedPane tabbedPane;
    
    public MainFrame_New() {
        initializeFrame();
        initializeComponents();
        addComponents();
    }
    
    private void initializeFrame() {
        setTitle("Loaning Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        setSize(1366, 768);
        setMinimumSize(new Dimension(1024, 700));
        setLocationRelativeTo(null);
    }
    
    private void initializeComponents() {
        tabbedPane = new JTabbedPane();
    }
    
    private void addComponents() {
        tabbedPane.addTab("Dashboard", new DashboardPanel_New());
        tabbedPane.addTab("Loan Accounts", new LoanAccountPanel_New());
        tabbedPane.addTab("Borrower Accounts", new BorrowerAccountPanel_New());
        tabbedPane.addTab("Payment Transactions", new PaymentsPanel_New());
        tabbedPane.addTab("Sample", new AddLoanAccountPanel_New());
        
        add(tabbedPane);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame_New().setVisible(true);
        });
    }
}
