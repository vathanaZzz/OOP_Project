package com.camsen.ui;

import com.camsen.model.User;
import com.camsen.service.AuthService;
import com.camsen.service.AuthenticationException;
import com.camsen.service.DeviceService;
import com.camsen.util.SessionManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

/** Login screen (matches the "Login Screen" design). */
public class LoginView extends BaseView {
    private final AuthService authService;   // depends on the interface, not an implementation

    private final TextField emailField = new TextField();
    private final PasswordField passwordField = new PasswordField();
    private final Label errorLabel = new Label();

    public LoginView(AuthService authService) { this.authService = authService; }

    @Override
    protected Parent build() {
        Label logo = new Label("CAMSEN");
        logo.getStyleClass().add("logo");

        Label title = new Label("Login into\nyour account");
        title.getStyleClass().add("login-title");
        Label subtitle = new Label("Take part in smart security");
        subtitle.getStyleClass().add("login-subtitle");
        VBox left = new VBox(6, title, subtitle);
        left.setAlignment(Pos.CENTER_LEFT);

        HBox center = new HBox(left, spacer(), buildCard());
        center.setAlignment(Pos.CENTER);
        center.setPadding(new Insets(0, 100, 40, 90));

        BorderPane root = new BorderPane();
        root.getStyleClass().add("login-root");
        BorderPane.setMargin(logo, new Insets(80, 0, 0, 90));
        root.setTop(logo);
        root.setCenter(center);
        return root;
    }

    private VBox buildCard() {
        emailField.setPromptText("Enter Text");
        passwordField.setPromptText("Enter Text");
        passwordField.setOnAction(e -> handleLogin());   // Enter key submits

        errorLabel.getStyleClass().add("error-label");
        errorLabel.setWrapText(true);

        Hyperlink forgot = new Hyperlink("Forgot your password?");
        forgot.setOnAction(e -> new Alert(Alert.AlertType.INFORMATION,
                "Please contact your administrator to reset your password.").showAndWait());

        Button login = new Button("Login");
        login.getStyleClass().add("primary-button");
        login.setDefaultButton(true);
        login.setOnAction(e -> handleLogin());

        HBox actions = new HBox(forgot, spacer(), login);
        actions.setAlignment(Pos.CENTER);

        VBox card = new VBox(8,
                new Label("Email"), emailField,
                gap(10),
                new Label("Password"), passwordField,
                errorLabel,
                gap(6),
                actions);
        card.getStyleClass().add("login-card");
        card.setPrefWidth(340);
        card.setMaxWidth(340);
        card.setPadding(new Insets(30, 16, 28, 16));
        return card;
    }

    private void handleLogin() {
        try {
            User user = authService.authenticate(emailField.getText(), passwordField.getText());
            SessionManager.getInstance().start(user);
            SceneManager.getInstance().show(new DashboardView(new DeviceService()));
        } catch (AuthenticationException ex) {
            errorLabel.setText(ex.getMessage());
            passwordField.clear();
        }
    }

    private static Region spacer() {
        Region r = new Region();
        HBox.setHgrow(r, Priority.ALWAYS);
        return r;
    }

    private static Region gap(double h) {
        Region r = new Region();
        r.setMinHeight(h);
        return r;
    }
}
