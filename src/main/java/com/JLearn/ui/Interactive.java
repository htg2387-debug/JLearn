package com.JLearn.ui;

import java.awt.event.MouseEvent;

public class Interactive extends JuiState {
    private final LoginDialog logDial =  new LoginDialog(mainFrame, COLUMNS);
    private final RegisterDialog regDial =  new RegisterDialog(mainFrame, COLUMNS);
    private boolean visible, isSuccess;
   

    public Interactive() {
        super();
        addButtonListener();
        loginListener();
        dashboardListener();
    }

  
    private void addButtonListener() {
        mainButtons[0].addMouseListener((ButtonListener) this::onLoginClicked);
    }

    protected void loginListener() {
        logDial.logButton.addActionListener(e -> {
            authenticate(logDial.logUser.getText(), logDial.logPass.getPassword());
        });
    }

    protected void dashboardListener() {
        mainButtons[1].addMouseListener((ButtonListener) this::onDashboardClicked);
    }

    protected String getUsername() {
        return logDial.logUser.getText();
    }

    protected void authenticate(String user, char[] pass) {
        if ((user.equals("abc") && String.valueOf(pass).equals("123")) == true) {
            logDial.setVisible(false);
            Utility.addComponents(mainPanel, soButton);
            visible = true;
            isSuccess = true;
        }
    }

    private void onLoginClicked(MouseEvent e) {
        logDial.setLocationRelativeTo(mainFrame);
        logDial.setVisible(!visible);
        mainButtons[0].setVisible(!visible);
        mainButtons[1].setVisible(!visible);
    }

    private void onDashboardClicked(MouseEvent e) {
        if (!isSuccess) {
            regDial.setLocationRelativeTo(mainFrame);
            regDial.setVisible(true);
        }
    }
}
