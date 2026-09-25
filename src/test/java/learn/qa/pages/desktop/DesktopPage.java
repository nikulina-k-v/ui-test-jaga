package learn.qa.pages.desktop;

import com.codeborne.selenide.SelenideElement;
import learn.qa.pages.BasePage;
import org.junit.jupiter.api.DisplayName;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$x;

public class DesktopPage extends BasePage {

    private final SelenideElement desktopHeader = $x("//div[@data-class='Page_headerContent']//span[text() = 'Рабочий стол']")
            .as("Заголовок рабочего стола");

    @DisplayName("Проверяем, что рабочий стол открыт")
    public DesktopPage desktopOpened() {
        desktopHeader.should(exist, Duration.ofSeconds(WAIT_TIME_AVERAGE_SEC));
        return this;
    }
}
