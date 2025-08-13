package org.petproj.budgettracker;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    private LoginView loginView;

    public LoginController(LoginView loginView){
        this.loginView = loginView;
        eventHandlers();
    }

    private void eventHandlers(){
        TextField usernameField = loginView.getUsernameField();
        PasswordField passwordField = loginView.getPasswordField();
        Button signInBtn = loginView.getSignInBtn();
        Button clearBtn = loginView.getClearBtn();

        clearBtn.setOnAction(actionEvent -> {
            usernameField.clear();
            passwordField.clear();
        });

        signInBtn.setOnAction(actionEvent -> {
            if(usernameField.getText().isEmpty() || passwordField.getText().isEmpty()){
                System.out.println("Fields are incomplete");
            }else{
                System.out.println("Sign in button pressed");
            }
        });
    }

}
