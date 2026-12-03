package com.JLearn.ui;

import javax.imageio.ImageIO;

import java.awt.*;
import javax.swing.*;

import com.formdev.flatlaf.FlatClientProperties;

public abstract class JuiState {
    protected  JMenuBar menubar;
    protected static  JFrame mainFrame;
    protected  final int COLUMNS = 10;
    protected  JToolBar toolbar;
    protected  JButton[] mainButtons;
    protected  JTextField searchField = new JTextField(COLUMNS);
    protected  JPanel mainPanel;
    protected  JMenu[] menu;
    private final Image background = loadBackground();
    String  s = FlatClientProperties.PLACEHOLDER_TEXT;

    protected  JuiState(){
        mainFrame = new JFrame("JLearn");
        searchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search.");
        mainPanel = new JPanel() {
        @Override
        protected void paintComponent(Graphics graphic) {
            super.paintComponent(graphic);
            if (background != null) {
                ((Graphics2D) graphic).setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                                                RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                graphic.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        }
      };
        juiStateInIt();
    }
    private static Image loadBackground() {
        try {
            return ImageIO.read(JuiState.class.getResource("/night_lake_4k.png"));
        } catch (Exception e) {
            return null;
        }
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
                    mainButtons[i].setCursor(Cursor.getPredefinedCursor(0));
                    mainButtons[i].setBackground(Color.DARK_GRAY);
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

    public JButton[] getMainButtons(){
       
        return mainButtons;
    }

    protected void juiStateInIt(){  
        Customizable.addComps(mainPanel,createMainButtons());
        mainPanel.add(searchField);
        setDefaultFrameState(mainFrame, true).add(mainPanel); 
    }
    public static JFrame getMainFrame(){
        return mainFrame;
    }

}
