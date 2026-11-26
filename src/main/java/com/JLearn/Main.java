package com.JLearn;
import com.JLearn.ui.Interactive;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.formdev.flatlaf.themes.FlatMacDarkLaf;

public class Main {
    public static void main(String[] args) {
        FlatMacDarkLaf.setup();
        UIManager.put("TitlePane.unifiedBackground", true); 
        UIManager.put("TitlePane.centerTitle", true);       
        UIManager.put("TitlePane.showIcon", false);  
        SwingUtilities.invokeLater(() -> new Interactive());

    }
}