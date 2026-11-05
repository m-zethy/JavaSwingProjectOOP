package javaswingprojectoop;

import GUI.*;
import ManagementClasses.*;
import DataStorageClasses.*;

import javax.swing.SwingUtilities;

public class JavaSwingProjectOOP {

    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {
        
            MainFrame_New mainframe = new MainFrame_New();
            mainframe.setVisible(true);
        });
        
    }
    
}
