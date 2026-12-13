package com.camsen.ui;

import javafx.animation.TranslateTransition;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.geometry.Pos;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

/** Custom control: an iOS-style on/off switch. */
public class ToggleSwitch extends StackPane {
    private final BooleanProperty selected = new SimpleBooleanProperty(false);
    private final Region thumb = new Region();

    public ToggleSwitch() {
        getStyleClass().add("toggle-switch");
        thumb.getStyleClass().add("toggle-thumb");
        setAlignment(Pos.CENTER_LEFT);
        setMinSize(40, 20); setPrefSize(40, 20); setMaxSize(40, 20);
        thumb.setMinSize(16, 16); thumb.setPrefSize(16, 16); thumb.setMaxSize(16, 16);
        thumb.setTranslateX(2);
        getChildren().add(thumb);

        setOnMouseClicked(e -> selected.set(!selected.get()));
        selected.addListener((obs, was, now) -> render(now, true));
    }

    public BooleanProperty selectedProperty() { return selected; }

    public void setSelected(boolean value) {
        selected.set(value);
        render(value, false);
    }

    private void render(boolean on, boolean animate) {
        getStyleClass().remove("on");
        if (on) getStyleClass().add("on");
        double x = on ? 22 : 2;
        if (animate) {
            TranslateTransition tt = new TranslateTransition(Duration.millis(120), thumb);
            tt.setToX(x);
            tt.play();
        } else {
            thumb.setTranslateX(x);
        }
    }
}
