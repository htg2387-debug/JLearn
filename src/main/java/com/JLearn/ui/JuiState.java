package com.JLearn.ui;

import java.awt.Color;
import java.awt.Cursor;

import javax.swing.*;

public abstract class JuiState {
    protected  JMenuBar menubar;
    protected  JFrame mainFrame;
    protected  final int COLUMNS = 10;
    protected  JToolBar toolbar;
    protected  JButton[] mainButtons;
    protected  JTextField searchField = new JTextField(COLUMNS);
    protected  JPanel mainPanel;
    protected  JMenu[] menu;
    protected  final JButton soButton = new JButton("Sign Out");


    protected  JuiState(){
        mainFrame = new JFrame("Learn Java");
        Utility.stylizedButton(soButton, new String[]{Colors.GREY,Colors.RED, Colors.DARK_RED, Colors.GREY, Colors.BLACK});
        mainPanel = new JPanel();
        juiStateInIt();
    }

    protected  JMenu[] createMenu() {
        if(menu == null){
         menu = new JMenu[Init.Menu.values().length];
            for (int i = 0; i < menu.length; i++){
                menu[i] = new JMenu(Init.Menu.values()[i].
                                toString().toLowerCase());
            }
       }
        return menu;
    }

    protected  JMenuBar createMenuBar(){
        menubar = new JMenuBar();
        for (JMenu m : createMenu()){
            menubar.add(m);
        }
        return menubar;
    }

    protected  JButton[] createMainButtons(){
        if(mainButtons == null){
            mainButtons = new JButton[Init.Button.values().length];
                for (int i = 0; i < mainButtons.length; i++){
                    mainButtons[i] = new JButton(Init.Button.values()[i].
                                         toString().toLowerCase());
                    mainButtons[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
        }
        return mainButtons;
    }

    protected JFrame setDefaultFrameState(JFrame frame, boolean resizable){
        setFrameState(frame);
        if(resizable){   
            frame.setJMenuBar(createMenuBar());
            frame.setResizable(true);
        }
        return frame;
    }

    protected JFrame setFrameState(JFrame frame){
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setBackground(Color.DARK_GRAY);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        return frame;
    }

    protected JToolBar createToolBar(JToolBar toolbar){
        if(toolbar == null){
          toolbar = new JToolBar();
          for (JButton b : createMainButtons()){
               toolbar.add(b);
             }
        }
        return toolbar;
    }

    protected void juiStateInIt(){  
        Utility.addComponents(mainPanel,createToolBar(toolbar), searchField);
        setDefaultFrameState(mainFrame, true).add(mainPanel); 
    }

}
