package learn.qa.pages.userProfile;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import learn.qa.pages.BasePage;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$x;

public class UserProfilePage extends BasePage {

    private final SelenideElement userPhoneNumberField = $x("//div[@data-class='UserProfileContent_value_7']//div[@data-testid='text-editable']//div[@data-class='TextEditable_content']");
    private final SelenideElement userPhoneNumberEditableField = $x("//div[@data-class='UserProfileContent_value_7']//div[@data-testid='text-editable']//div[@data-class='TextEditable_input']");

    private final SelenideElement editPhoneNumberButton = $x("//button[@data-testid='button-editable']");

    private final SelenideElement savePhoneNumberButton = $x("//div[@data-testid='text-editable']//button[@data-testid='iconButton']");

    @Step("Считываем номер телефона со страницы")
    public String getPhoneNumber() {
        return userPhoneNumberField.should(exist, Duration.ofSeconds(WAIT_TIME_AVERAGE_SEC)).getText();
    }

    @Step("Вводим номер телефона")
    public UserProfilePage editPhoneNumber(String phoneNumber) {
        editPhoneNumberButton.click();
        userPhoneNumberEditableField.should(exist, Duration.ofSeconds(WAIT_TIME_AVERAGE_SEC)).setValue(phoneNumber);
        savePhoneNumberButton.should(exist, Duration.ofSeconds(WAIT_TIME_AVERAGE_SEC)).click();
        return this;
    }
}
