package com.camsen.ui;

import com.camsen.model.User;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Consumer;

/** Reusable UI component: INHERITANCE from VBox + callbacks for loose coupling. */
public class Sidebar extends VBox {
    private final Map<NavItem, Button> buttons = new EnumMap<>(NavItem.class);

    public Sidebar(User user, Consumer<NavItem> onNavigate, Runnable onLogout) {
        super(6);
        getStyleClass().add("sidebar");
        setPrefWidth(110);
        setPadding(new Insets(18, 10, 18, 10));

        Label logo = new Label("CAMSEN");
        logo.getStyleClass().add("sidebar-logo");
        getChildren().add(logo);

        Region top = new Region();
        top.setMinHeight(40);
        getChildren().add(top);

        for (NavItem item : NavItem.values()) {
            Button b = new Button(item.getIcon() + "  " + item.getLabel());
            b.getStyleClass().add("nav-item");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setAlignment(Pos.CENTER_LEFT);
            // polymorphic permission check
            b.setDisable(item.isAdminOnly() && !user.canManageUsers());
            b.setOnAction(e -> { setActive(item); onNavigate.accept(item); });
            buttons.put(item, b);
            getChildren().add(b);
        }
        setActive(NavItem.DASHBOARD);

        Region grow = new Region();
        VBox.setVgrow(grow, Priority.ALWAYS);
        Button logout = new Button("\u21E6  Logout");
        logout.getStyleClass().add("nav-item");
        logout.setMaxWidth(Double.MAX_VALUE);
        logout.setAlignment(Pos.CENTER_LEFT);
        logout.setOnAction(e -> onLogout.run());
        getChildren().addAll(grow, logout);
    }

    private void setActive(NavItem active) {
        buttons.forEach((item, btn) -> {
            btn.getStyleClass().remove("active");
            if (item == active) btn.getStyleClass().add("active");
        });
    }
}
