import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.interactions.Actions;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class DemoQaTest {

    private static final String BUTTONS_PAGE = "https://demoqa.com/buttons";
    private static final String TOOL_TIPS_PAGE = "https://demoqa.com/tool-tips";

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
    @DisplayName("Проверка двойного клика по кнопке")
    void shouldDoubleClickButton() {
        open(BUTTONS_PAGE);

        SelenideElement doubleClickButton = $("#doubleClickBtn");
        doubleClick(doubleClickButton);

        $("#doubleClickMessage")
                .shouldHave(text("You have done a double click"));
    }

    @Test
    @DisplayName("Проверка появления подсказки при наведении курсора")
    void shouldShowTooltipOnHover() {
        open(TOOL_TIPS_PAGE);

        SelenideElement hoverButton = $("#toolTipButton");
        hover(hoverButton);

        $(".tooltip-inner")
                .shouldHave(text("You hovered over the Button"));
    }
}
