package com.JLearn.ui;

import java.awt.*;
import javax.swing.*;

public class LoginDialog extends JDialog {
    protected final JPanel logPanel = new JPanel(new GridLayout(0, 1, 0, 8));
    protected final JButton logButton = new JButton("Enter");
    protected final JTextField logUser = new JTextField(10);
    protected final JPasswordField logPass = new JPasswordField(10);
    protected final JPanel wrapper = new JPanel(new GridBagLayout());
    

    public LoginDialog(JFrame mainFrame, int columns) {
        super(mainFrame, "Authenticator", true);
        
        Utility.setUpDialogBox(this, wrapper, logPanel,20, new Dimension(250,250));
        Utility.addComponents(logPanel,new JLabel("Username"), logUser,
                              new JLabel("Password"), logPass, logButton);
        this.pack();
    }
}
