package learn.qa.pages.mainMenu;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import learn.qa.pages.BasePage;
import learn.qa.pages.userProfile.UserProfilePage;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$x;

public class MainMenuPage extends BasePage {
    private final SelenideElement userProfileAvatar = $x("//div[@data-class='UserProfileAvatar_wrapper']");

    private final SelenideElement openUserProfilePopUpMenuItem = $x("//div[@data-testid='dropdownMenuItem']/span[text() = 'Открыть профиль']");

    public static MainMenuPage getMainMenu() {
        return new MainMenuPage();
    }

    @Step("Открываем страницу профиля пользователя")
    public UserProfilePage toUserProfile() {
        userProfileAvatar.should(exist).click();
        openUserProfilePopUpMenuItem.should(exist).click();
        return new UserProfilePage();
    }
}
