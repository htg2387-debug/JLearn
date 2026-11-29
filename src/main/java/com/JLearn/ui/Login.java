package com.JLearn.ui;

import java.awt.*;
import javax.swing.*;

import com.formdev.flatlaf.extras.FlatSVGIcon;

public class Login extends JDialog implements Customizable{
    private JPanel panel = new JPanel(new GridLayout(0, 1, 0, 8));
    JButton button = new JButton("Enter");
    JTextField username = new JTextField(10);
    JPasswordField password = new JPasswordField(10);
    private  JPanel wrapper = new JPanel(new GridBagLayout());
    private  JLabel u = new JLabel("Email");
    private  JLabel p = new JLabel("Password");
    private  FlatSVGIcon icon = new FlatSVGIcon("lock.svg");
    private  Dimension d = new Dimension(250,250);

    public Login(JFrame mainFrame, int columns) {
        super(mainFrame, "Authenticator", true);
        setUpDialogBox(this, wrapper, panel,20,d );
        setIconImage(icon.getImage());
        addComps(panel,u, username, p, password, button);
        styledBtn(button, true, false);
        pack();
    }
}
