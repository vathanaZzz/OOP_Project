package com.camsen.ui;

import javafx.scene.Parent;

/** INTERFACE: every screen exposes a root node and a lifecycle hook. */
public interface View {
    Parent getRoot();
    default void onShow() {}
    default void onHide() {}
}
