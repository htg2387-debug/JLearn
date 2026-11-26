package com.JLearn.ui;

import java.awt.Color;
import java.awt.Container;
import javax.swing.*;
import java.awt.Dimension;

import com.formdev.flatlaf.FlatClientProperties;



public class Utility {
     public static <T extends JComponent> T addComponents(T parent, JComponent... nComp){
        for(JComponent arr: nComp){
           parent.add(arr);
       
        }
           parent.revalidate();
           parent.repaint();  
        return parent;
    }   
      public static <T extends Container> T addComponents(T parent, Container... nComp){
        for(Container arr: nComp){
           parent.add(arr);
          
        }
        parent.revalidate();
        parent.repaint();  
        return parent;
    }   
    public static void setUpDialogBox(JDialog dialog, JPanel wrapper, 
                                JPanel main, int s, Dimension d){
        main.setBorder(BorderFactory.createEmptyBorder(s,s,s,s));
        wrapper.setPreferredSize(d);
        wrapper.add(main);
        dialog.setContentPane(wrapper);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setResizable(false);
        dialog.getRootPane().putClientProperty(FlatClientProperties.TITLE_BAR_SHOW_ICON, true);
        dialog.pack();
    }
      public static JButton stylizedButton(JButton button, String[] color) {
        button.setForeground(Color.WHITE);
        button.putClientProperty(FlatClientProperties.STYLE,
            "background:"+color[0]+";" +
            "hoverBackground:"+color[1]+";" +
            "pressedBackground:"+color[1]+";" +
            "borderColor:"+color[1]+";"+
            "hoverBorderColor:"+color[1]+";"+
            "borderWidth: 1;"
        );
        return button;
    }

}
