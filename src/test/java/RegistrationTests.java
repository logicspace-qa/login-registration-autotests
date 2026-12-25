import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import com.codeborne.selenide.Configuration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class RegistrationTests {
    //https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/register
    //register-login-input
    //register-password-input
    //confirm-password-input
    //register-error-message


    @Test
    @Disabled("todo: add random username generation")
    void successfulRegistrationTest() {
          open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/register");
        $("[data-testid=\"register-login-input\"]").setValue("user1");
        $("[data-testid=\"register-password-input\"]").setValue("password1");
        $("[data-testid=\"confirm-password-input\"]").setValue("password1").pressEnter();
        $("[data-testid=\"welcome-message\"]").shouldBe(text(" Welcome, user1!"));
        closeWebDriver();
    }

    @Test
    void existingUserWrongRegistrationTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/register");
        $("[data-testid=\"register-login-input\"]").setValue("user1");
        $("[data-testid=\"register-password-input\"]").setValue("password1");
        $("[data-testid=\"confirm-password-input\"]").setValue("password1").pressEnter();
        $("[data-testid=\"register-error-message\"]").shouldBe(text("Username already taken"));
        closeWebDriver();
    }
    @Test
    void passwordMismatchTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/register");
        $("[data-testid=\"register-login-input\"]").setValue("user2");
        $("[data-testid=\"register-password-input\"]").setValue("password1");
        $("[data-testid=\"confirm-password-input\"]").setValue("password2").pressEnter();
        $("[data-testid=\"register-error-message\"]").shouldBe(text("Passwords do not match"));
        closeWebDriver();
    }

    @Test
    void shortPasswordTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/register");
        $("[data-testid=\"register-login-input\"]").setValue("user2");
        $("[data-testid=\"register-password-input\"]").setValue("pas1");
        $("[data-testid=\"confirm-password-input\"]").setValue("pas1").pressEnter();
        $("[data-testid=\"register-error-message\"]").shouldBe(text("Password must be at least 6 characters"));
        closeWebDriver();
    }

    @Test
    void missingConfirmPasswordTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/register");
        $("[data-testid=\"register-login-input\"]").setValue("user2");
        $("[data-testid=\"register-password-input\"]").setValue("password1");
        $("[data-testid=\"confirm-password-input\"]").setValue("").pressEnter();
        $("[data-testid=\"register-error-message\"]").shouldBe(text("Passwords do not match"));
        closeWebDriver();
    }

}
