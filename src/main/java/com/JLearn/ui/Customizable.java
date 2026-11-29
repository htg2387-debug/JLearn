package com.JLearn.ui;

import javax.swing.*;

import java.util.Arrays;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.ConvolveOp;
import java.awt.image.Kernel;

import com.formdev.flatlaf.FlatClientProperties;


public interface Customizable {

    public static  <T extends JComponent> T addComps(T parent, JComponent... nComp){
        for(JComponent arr: nComp){
           parent.add(arr);
        }
           parent.revalidate();
           parent.repaint();  

        return parent;
       }   
     default  <T extends Container> T addComps(T parent, Container... nComp){
        for(Container arr: nComp){
           parent.add(arr);  
        }
        parent.revalidate();
        parent.repaint();  

        return parent;
    }   
    default JDialog setUpDialogBox(JDialog dialog, JPanel wrapper, JPanel main, int len, Dimension d){
        main.setBorder(BorderFactory.createEmptyBorder(len,len,len,len));

        wrapper.setPreferredSize(d);
        wrapper.add(main);

        dialog.setContentPane(wrapper);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setResizable(false);
        dialog.getRootPane().putClientProperty(FlatClientProperties.TITLE_BAR_SHOW_ICON, true);
        dialog.pack();
        
        return dialog;
    }

     default JButton stylizedButton(JButton button, String[] color) {
        button.setForeground(Color.WHITE);
        String var = "background:"+color[0]+";"+"hoverBackground:"+color[1]+";"+"pressedBackground:"+color[1]+";"+"borderColor:"+color[1]+";"+"hoverBorderColor:"+color[1]+";"+"borderWidth:1;";
        button.putClientProperty(FlatClientProperties.STYLE,var);
    
        return button;
    }
   default void styledBtn(JButton button, boolean login, boolean signout){
        if (login)  {
        stylizedButton(button, new String[]{ "#10c88483", "#10c885cd", "#10c884de", "#0a2d2000", "#268361cd" });
        }
        
        if (signout) {
        stylizedButton(button, new String[]{ "#6761619c", "#ef18187b", "#e90d0dd3", "#0a2d2000", "#74585861" });
        }
    }

}
