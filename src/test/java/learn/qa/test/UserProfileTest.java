package learn.qa.test;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import learn.qa.config.LocalConfig;
import learn.qa.pages.userProfile.UserProfilePage;
import org.json.JSONObject;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.given;
import static learn.qa.pages.auth.StartPage.openStartPage;
import static learn.qa.pages.mainMenu.MainMenuPage.getMainMenu;
import static learn.qa.test.api.ApiAuthUtils.getToken;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Тест профиля пользователя")
public class UserProfileTest {

    private static final String PRECONDITION_PHONE = "89997774422";
    private static final String NEW_PHONE = "89991112233";

    private String login;
    private String password;
    private String token;
    private String initialPhone;
    private UserProfilePage profilePage;

    @BeforeEach
    void before() {
        login = "";
        password = "";

        token = getToken(login, password, LocalConfig.INSTANCE.backendUrl());
        assertNotNull(token, "Токен не должен быть null");

        initialPhone = getUserPhoneNumberViaApi();
        setUserPhoneNumberViaApi(PRECONDITION_PHONE);
    }

    @AfterEach
    void after() {
        setUserPhoneNumberViaApi(initialPhone != null ? initialPhone : "");
    }

    @Test
    @DisplayName("Изменение номера телефона пользователя")
    void changeUserPhoneNumber() {
        loginAndOpenDesktop();
        openUserProfile();
        assertPhoneInProfile(PRECONDITION_PHONE);

        changePhoneInProfileViaUi(NEW_PHONE);
        Selenide.refresh();
        assertPhoneInProfile(NEW_PHONE);
        assertPhoneInApi(NEW_PHONE);
    }

    @Step("UI. Авторизация и открытие рабочего стола")
    private void loginAndOpenDesktop() {
        openStartPage()
                .inputLogin(login)
                .inputPassword(password)
                .clickLogin()
                .desktopOpened();
    }

    @Step("UI. Переход на страницу профиля сотрудника")
    private void openUserProfile() {
        profilePage = getMainMenu().toUserProfile();
    }

    @Step("UI. Проверка номера телефона в профиле: ожидаем '{expectedPhone}'")
    private void assertPhoneInProfile(String expectedPhone) {
        Assertions.assertEquals(expectedPhone, profilePage.getPhoneNumber(),
                "Номер телефона, отображаемый в профиле, не совпадает с ожидаемым");
    }

    @Step("UI. Изменение номера телефона в профиле на '{newPhone}'")
    private void changePhoneInProfileViaUi(String newPhone) {
        profilePage.editPhoneNumber(newPhone);
    }

    @Step("API. Получение номера телефона пользователя")
    private String getUserPhoneNumberViaApi() {
        return given()
                .filter(new AllureRestAssured())
                .baseUri(LocalConfig.INSTANCE.backendUrl())
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/team/userProfile/" + login)
                .then()
                .statusCode(200)
                .log().body()
                .extract()
                .path("personalPhone");
    }

    @Step("API. Проверка номера телефона через API: ожидаем '{expectedPhone}'")
    private void assertPhoneInApi(String expectedPhone) {
        Assertions.assertEquals(expectedPhone, getUserPhoneNumberViaApi(),
                "Номер телефона, полученный через API, не совпадает с ожидаемым");
    }

    @Step("API. Установка номера телефона '{phone}'")
    private void setUserPhoneNumberViaApi(String phone) {
        String rawResponse = given()
                .filter(new AllureRestAssured())
                .baseUri(LocalConfig.INSTANCE.backendUrl())
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/team/userProfile/" + login)
                .then()
                .statusCode(200)
                .extract()
                .asString();

        JSONObject user = new JSONObject(rawResponse);
        user.put("personalPhone", phone);

        given()
                .filter(new AllureRestAssured())
                .baseUri(LocalConfig.INSTANCE.backendUrl())
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .body(user.toString())
                .when()
                .put("/team/userProfile/save")
                .then()
                .statusCode(200)
                .log().body();
    }
}