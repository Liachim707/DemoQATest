import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.interactions.Actions;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class DemoQaTest {

    private void doubleClick(SelenideElement element) {
        new Actions(getWebDriver())
                .doubleClick(element)
                .perform();
    }

    private void hover(SelenideElement element) {
        new Actions(getWebDriver())
                .moveToElement(element)
                .perform();
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    void shouldDoubleClickButton() {
        open("https://demoqa.com/buttons");

        SelenideElement doubleClickButton =
                $("#doubleClickBtn");

        doubleClick(doubleClickButton);

        $("#doubleClickMessage")
                .shouldHave(text("You have done a double click"));
    }

    @Test
    void shouldShowTooltipOnHover() {
        open("https://demoqa.com/tool-tips");

        SelenideElement hoverButton =
                $("#toolTipButton");

        hover(hoverButton);

        $(".tooltip-inner")
                .shouldHave(text("You hovered over the Button"));
    }
}
