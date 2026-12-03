package com.devonfw.ide.gui.core.modal;

import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import com.devonfw.ide.gui.App;

/**
 * Custom Alert class for IDEasy to allow interaction via the CLIs questions/modals/selections.
 */
public class IdeDialog extends Alert {

  /**
   * @param alertType the {@link AlertType} of the alert (e.g. INFORMATION, CONFIRMATION, etc.).
   */
  public IdeDialog(AlertType alertType) {

    super(alertType);
    setupDefaultProperties();
  }

  /**
   * @param alertType the {@link AlertType} of the alert (e.g. INFORMATION, CONFIRMATION, etc.).
   * @param message main message displayed in the dialoge
   * @param buttonTypes defines the different buttons that the alert displays.
   */
  public IdeDialog(AlertType alertType, String message, ButtonType... buttonTypes) {

    super(alertType, message, buttonTypes);
    setupDefaultProperties();
  }

  private void setupDefaultProperties() {

    setTitle("IDEasy");

    setOnShowing(event -> {
      Scene scene = getDialogPane().getScene();
      Stage stage = (Stage) scene.getWindow();
      stage.getIcons().add(new Image(App.ICON_PATH));
      // the dialog pane is not the root of its scene, so the design system has to be added to the scene to resolve its colors
      if (!scene.getStylesheets().contains(App.DESIGN_SYSTEM_STYLESHEET)) {
        scene.getStylesheets().add(App.DESIGN_SYSTEM_STYLESHEET);
      }
    });
  }
}
