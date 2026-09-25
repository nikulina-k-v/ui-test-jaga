package learn.qa.test.api;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Авторизация")
public class FirstApiTest {

    private String userMail;
    private String userPassword;
    private String backendUrl;

    @BeforeEach
    void before() {
        userMail = "";
        userPassword = "";
        backendUrl = "";
    }

    @Test
    public void test() {
        // 1. Получаем токен авторизации
        String token = getToken();
        // 2. Проверяем, что токен не пустой (базовая валидация)
        assertNotNull(token, "Токен не должен быть null");

        // 3. Выполняем запрос к защищённому эндпоинту, передавая токен в заголовке
        given()
                .filter(new AllureRestAssured())           // логируем и этот запрос
                .baseUri(backendUrl)
                .header("Authorization", "Bearer " + token) // добавляем токен
                .contentType(ContentType.JSON)
                .expect()
                .statusCode(200)                            // ожидаем успешный ответ
                .body("user.mail", equalTo(userMail))     // проверяем, что в ответе вернулась почта пользователя
                .when()
                .get("/auth/me").then()
                .log().all();                    // <-- выводит в консоль всё: статус, заголовки, тело                    // защищённый эндпоинт
    }


    @Step("API. Авторизация")
    private String getToken() {
        final String body = new JSONObject()
                .put("mail", userMail)
                .put("password", userPassword)
                .toString();
        return given()
                .filter(new AllureRestAssured())
                .baseUri(backendUrl)
                .body(body)
                .contentType(ContentType.JSON)
                .expect()
                .statusCode(200)
                .when()
                .post("/auth/login")
                .jsonPath()
                .getString("accessToken");
    }
}
