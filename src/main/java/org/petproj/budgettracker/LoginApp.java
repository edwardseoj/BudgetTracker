package org.petproj.budgettracker;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginApp extends Application {



    @Override
    public void start(Stage stage) throws IOException {
        //create view
        LoginView loginView = new LoginView();

        LoginController loginController = new LoginController(loginView);

        //create scene and show stage
        Scene authScene = new Scene(loginView.getRoot(), 1280, 720);
        stage.setTitle("Landing page");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.setScene(authScene);
        stage.show();
    }
}
