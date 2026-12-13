package com.camsen;

import com.camsen.service.InMemoryAuthService;
import com.camsen.ui.LoginView;
import com.camsen.ui.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

/** Application entry point. */
public class Main extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("CAMSEN \u2013 Smart Security");
        stage.setMinWidth(980);
        stage.setMinHeight(600);
        SceneManager.getInstance().init(stage);
        SceneManager.getInstance().show(new LoginView(new InMemoryAuthService()));
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}
