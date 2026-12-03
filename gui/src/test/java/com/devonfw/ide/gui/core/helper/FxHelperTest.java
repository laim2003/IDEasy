package com.devonfw.ide.gui.core.helper;

import static org.assertj.core.api.Assertions.assertThat;

import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import org.junit.jupiter.api.Test;

import com.devonfw.ide.gui.UIBasedApplicationTest;

/**
 * Tests of {@link FxHelper}.
 */
public class FxHelperTest extends UIBasedApplicationTest {

  @Override
  public void start(Stage stage) {

    // the tests only need the running JavaFX toolkit, no scene
  }

  /**
   * The Inter font of the design system is bundled with the GUI, so it has to be found by its family name in both weights the design system uses, regardless
   * of the fonts installed on the operating system.
   */
  @Test
  void testLoadBundledFontsProvidesInter() {

    FxHelper.loadBundledFonts();

    Font regular = Font.font("Inter", FontWeight.NORMAL, 16);
    Font bold = Font.font("Inter", FontWeight.BOLD, 40);
    assertThat(regular.getFamily()).as("family of the text body font").isEqualTo("Inter");
    assertThat(regular.getStyle()).as("style of the text body font").isEqualTo("Regular");
    assertThat(bold.getFamily()).as("family of the title font").isEqualTo("Inter");
    assertThat(bold.getStyle()).as("style of the title font").isEqualTo("Bold");
  }
}
