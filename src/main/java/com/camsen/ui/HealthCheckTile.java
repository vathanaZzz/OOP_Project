package com.camsen.ui;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.VBox;

/** A heart icon tile whose BPM is observable (bind or update it). */
public class HealthCheckTile extends VBox {
    private final IntegerProperty bpm = new SimpleIntegerProperty(0);

    public HealthCheckTile() {
        super(2);
        getStyleClass().add("health-tile");
        setAlignment(Pos.CENTER);

        Label heart = new Label("\u2665");
        heart.getStyleClass().add("heart");
        Label caption = new Label("Health Check");
        caption.getStyleClass().add("tile-caption");
        Label value = new Label();
        value.getStyleClass().add("tile-value");
        value.textProperty().bind(bpm.asString("%d bpm"));

        Tooltip.install(this, new Tooltip("Click to refresh vitals"));
        getChildren().addAll(heart, caption, value);
    }

    public IntegerProperty bpmProperty() { return bpm; }
}
