package com.camsen.ui;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

/** Temporary page for sections that are not built yet (User, Activity, Setting). */
public class PlaceholderPane extends StackPane {
    public PlaceholderPane(String title) {
        getStyleClass().add("placeholder-pane");
        Label l = new Label(title + " page \u2013 coming soon");
        l.getStyleClass().add("placeholder-text");
        setAlignment(Pos.CENTER);
        getChildren().add(l);
    }
}
