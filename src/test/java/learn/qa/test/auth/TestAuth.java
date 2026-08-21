package learn.qa.test.auth;

import learn.qa.test.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static learn.qa.pages.auth.StartPage.openStartPage;

@DisplayName("Авторизация")
public class TestAuth extends BaseTest {

    private  String login;
    private  String password;

    @BeforeEach
    void before() {
         login = "qa_minion10@rt.ru";
         password = "Henchmen25GC!";
    }

    @Test
    @DisplayName("Авторизация пользователя. Валидный сценарий.")
    void testAuth() {
        openStartPage()
                .inputLogin(login)
                .inputPassword(password)
                .clickLogin()
                .desktopOpened();
    }
}
