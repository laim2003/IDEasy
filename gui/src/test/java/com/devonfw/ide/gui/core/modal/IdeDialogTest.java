package com.devonfw.ide.gui.core.modal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.testfx.util.WaitForAsyncUtils.waitForFxEvents;

import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.stage.Stage;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import com.devonfw.ide.gui.UIBasedApplicationTest;

/**
 * Tests of {@link IdeDialog}.
 */
public class IdeDialogTest extends UIBasedApplicationTest {

  private IdeDialog dialog;

  @Override
  public void start(Stage stage) {

    // every test creates and shows its own dialog
  }

  @AfterEach
  void closeDialog() {

    if (this.dialog != null) {
      interact(() -> this.dialog.close());
    }
  }

  /**
   * Dialogs use the button design of the design system: the default button (e.g. OK) is a primary button, the others (e.g. Cancel) are secondary buttons.
   */
  @Test
  void testDialogButtonsUseDesignSystem() {

    interact(() -> {
      this.dialog = new IdeDialog(AlertType.CONFIRMATION, "Do you want to continue?");
      this.dialog.show();
    });
    waitForFxEvents();

    Button okButton = (Button) this.dialog.getDialogPane().lookupButton(ButtonType.OK);
    Button cancelButton = (Button) this.dialog.getDialogPane().lookupButton(ButtonType.CANCEL);
    assertThat(backgroundColorOf(okButton)).as("default button is a primary button").isEqualTo(Color.web("#49BEEB"));
    assertThat(backgroundColorOf(cancelButton)).as("other buttons are secondary buttons").isEqualTo(Color.web("#FFFFFF"));
  }

  private static Paint backgroundColorOf(Button button) {

    return button.getBackground().getFills().getLast().getFill();
  }
}
