package com.camsen.ui;

import com.camsen.model.Room;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

import java.util.function.Consumer;

/** A small card showing a room thumbnail and an "Enlarge View" button. */
public class RoomCard extends VBox {
    public RoomCard(Room room, Consumer<Room> onEnlarge) {
        super(6);
        getStyleClass().add("room-card");
        setPadding(new Insets(8));
        setPrefWidth(114);

        Label name = new Label(room.getName());
        name.getStyleClass().add("room-name");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox top = new HBox(name, spacer, new Label("\u22EE"));
        top.setAlignment(Pos.CENTER_LEFT);

        Region thumb = new Region();
        thumb.getStyleClass().add("room-thumb");
        thumb.setPrefSize(98, 56);

        Button enlarge = new Button("\u2922  Enlarge View");
        enlarge.getStyleClass().add("link-button");
        enlarge.setOnAction(e -> onEnlarge.accept(room));

        getChildren().addAll(top, thumb, enlarge);
    }
}
