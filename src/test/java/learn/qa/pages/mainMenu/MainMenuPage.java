package learn.qa.pages.mainMenu;

import com.codeborne.selenide.SelenideElement;
import learn.qa.pages.BasePage;

import static com.codeborne.selenide.Selenide.$x;

public class MainMenuPage extends BasePage {
    private final SelenideElement userProfileAvatar = $x("//div[@data-class='UserProfileAvatar_wrapper']");

    private final SelenideElement openUserProfilePopUpMenuItem = $x("//div[@data-testid='dropdownMenuItem']/span[text() = 'Открыть профиль']");

}
