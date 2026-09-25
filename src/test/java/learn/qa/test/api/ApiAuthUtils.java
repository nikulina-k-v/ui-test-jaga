package learn.qa.test.api;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import org.json.JSONObject;

import static io.restassured.RestAssured.given;

public class ApiAuthUtils {

    @Step("API. Авторизация")
    public static String getToken(String userMail, String userPassword, String backendUrl) {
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
