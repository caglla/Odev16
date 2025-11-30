package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Condition.*;

public class ButtonsPage {

    private final SelenideElement buttonsMenuItem = $(byText("Buttons"));
    private final SelenideElement clickMeButton = $x("//button[text()='Click Me']");
    private final SelenideElement dynamicClickMessage = $("#dynamicClickMessage");

    public ButtonsPage openPage() {
        open("https://demoqa.com/elements");
        return this;
    }

    public ButtonsPage clickButtonsMenu() {
        buttonsMenuItem.click();
        return this;
    }

    public ButtonsPage clickClickMeButton() {
        clickMeButton.scrollIntoView(true).click();
        return this;
    }

    public ButtonsPage assertDynamicClickMessage() {
        dynamicClickMessage
                .shouldBe(visible)
                .shouldHave(text("You have done a dynamic click"));
        return this;
    }
}
