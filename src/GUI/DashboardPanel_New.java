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
public class DashboardPanel_New extends JPanel{
    
    public DashboardPanel_New() {
        setLayout(new BorderLayout());
        
        JLabel lblTitle = new JLabel("Dashboard");
            lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
            
        add(lblTitle, BorderLayout.NORTH);    
        
    }
    
}
