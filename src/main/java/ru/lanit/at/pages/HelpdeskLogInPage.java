package ru.lanit.at.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import ru.lanit.at.utils.web.annotations.Name;
import ru.lanit.at.utils.web.pagecontext.WebPage;

import static com.codeborne.selenide.Selenide.$;

@Name(value = "Helpdesk Log In")
public class HelpdeskLogInPage extends WebPage {

    @Name("поле Username")
    private SelenideElement usernameField = $(By.id("username"));

    @Name("поле Password")
    private SelenideElement passwordField = $(By.id("password"));

    @Name("кнопка Login")
    private SelenideElement loginButton = $(By.cssSelector("[type='submit']"));
}
