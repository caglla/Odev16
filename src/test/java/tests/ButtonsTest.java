package tests;

import org.junit.jupiter.api.Test;
import pages.ButtonsPage;

public class ButtonsTest extends BaseTest {

    @Test
    void clickButtonTest() {
        ButtonsPage buttonsPage = new ButtonsPage();

        buttonsPage
                .openPage()
                .clickButtonsMenu()
                .clickClickMeButton()
                .assertDynamicClickMessage();
    }
}
