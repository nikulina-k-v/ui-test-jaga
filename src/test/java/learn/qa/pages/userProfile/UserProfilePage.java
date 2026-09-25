package learn.qa.pages.userProfile;

import com.codeborne.selenide.SelenideElement;
import learn.qa.pages.BasePage;

import static com.codeborne.selenide.Selenide.$x;

public class UserProfilePage extends BasePage {

    private final SelenideElement userPhoneNumberField = $x("//div[@data-class='UserProfileContent_value_7']//div[@data-testid=\"text-editable\"]//div");

    private final SelenideElement editPhoneNumberButton = $x("//button[@data-testid='button-editable']");

    private final SelenideElement savePhoneNumberButton = $x("//div[@data-testid='text-editable']//button[@data-testid='iconButton']");


}
