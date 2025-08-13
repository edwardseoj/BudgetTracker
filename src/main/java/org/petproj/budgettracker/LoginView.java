package org.petproj.budgettracker;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class LoginView {
    private VBox root;
    private Text title;
    private GridPane grid;
    private TextField usernameField;
    private PasswordField passwordField;
    private Button signInBtn;
    private  Button clearBtn;

    public LoginView(){
        initView();
    }

    private void initView(){

        root = new VBox(10);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(15,15,15,15));

        title = new Text("Budget Tracker");

        //Grid for forms and buttons
        grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);

        //username
        Label username = new Label("Username: ");
        usernameField = new TextField();
        usernameField.setPromptText("enter username");

        //password
        Label password = new Label("Password");
        passwordField = new PasswordField();
        passwordField.setPromptText("enter password");

        //buttons
        signInBtn = new Button();
        clearBtn = new Button();
        signInBtn.setText("Sign in");
        signInBtn.setAlignment(Pos.BASELINE_LEFT);
        clearBtn.setText("Clear");
        clearBtn.setAlignment(Pos.BASELINE_LEFT);

        //populate grid
        grid.add(username, 0, 0);
        grid.add(usernameField, 1, 0);
        grid.add(password, 0, 1);
        grid.add(passwordField, 1, 1);
        grid.add(signInBtn, 0,2);
        grid.add(clearBtn, 1,2);

        // populate root
        root.getChildren().addAll(title, grid);
    }


    //getters

    public VBox getRoot() {
        return root;
    }

    public Text getTitle() {
        return title;
    }

    public GridPane getGrid() {
        return grid;
    }

    public TextField getUsernameField() {
        return usernameField;
    }

    public PasswordField getPasswordField() {
        return passwordField;
    }

    public Button getSignInBtn() {
        return signInBtn;
    }

    public Button getClearBtn() {
        return clearBtn;
    }
}
