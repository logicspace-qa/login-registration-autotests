import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class LoginTests {
    @Test
    void successfulLoginTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");
        $("[data-testid=\"login-input\"]").setValue("user1");
        $("[data-testid=\"password-input\"]").setValue("password1").pressEnter();
        $("[data-testid=\"welcome-message\"]").shouldBe(text(" Welcome, user1!"));
        closeWebDriver();
    }


    @Test
    void wrongPasswordTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");
        $("[data-testid=\"login-input\"]").setValue("user1");
        $("[data-testid=\"password-input\"]").setValue("WRONGPASSWORD").pressEnter();
        $("[data-testid=\"error-message\"]").shouldBe(text(" Wrong login or password"));
        closeWebDriver();
    }

    @Test
    void nissingPasswordTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");
        $("[data-testid=\"login-input\"]").setValue("user1").pressEnter();
        $("[data-testid=\"error-message\"]").shouldBe(text("Password is required (minimum 6 characters)"));
        closeWebDriver();
    }
    @Test
    void missingLoginTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");
        $("[data-testid=\"login-input\"]").setValue("user1");
        $("[data-testid=\"password-input\"]").setValue("").pressEnter();
        $("[data-testid=\"error-message\"]").shouldBe(text("Password is required (minimum 6 characters)"));
        closeWebDriver();
    }
    @Test
    void nonExistingUserTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");
        $("[data-testid=\"login-input\"]").setValue("uslkfdvmer1");
        $("[data-testid=\"password-input\"]").setValue("password1").pressEnter();
        $("[data-testid=\"error-message\"]").shouldBe(text("Wrong login or password"));
        closeWebDriver();
    }

    @Test
    void emptyFieldsTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");
        $("[data-testid=\"login-input\"]").setValue("");
        $("[data-testid=\"password-input\"]").setValue("").pressEnter();
        $("[data-testid=\"error-message\"]").shouldBe(text("Login and password are required (minimum 3 and 6 characters)"));
        closeWebDriver();
    }
}
