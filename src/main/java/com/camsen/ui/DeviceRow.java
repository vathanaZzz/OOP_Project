package com.camsen.ui;

import com.camsen.model.Device;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

/** ABSTRACT UI COMPONENT: a row with a device name and a control on the right.
 *  Subclasses decide WHICH control is shown (POLYMORPHISM). */
public abstract class DeviceRow extends HBox {
    protected final Device device;

    protected DeviceRow(Device device) {
        this.device = device;
        getStyleClass().add("device-row");
        setAlignment(Pos.CENTER_LEFT);

        Label name = new Label(device.getName());
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        getChildren().addAll(name, spacer, createControl());
    }

    protected abstract Node createControl();
}
