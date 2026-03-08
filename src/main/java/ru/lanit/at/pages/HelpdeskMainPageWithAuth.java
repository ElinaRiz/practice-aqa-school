package ru.lanit.at.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import ru.lanit.at.utils.web.annotations.Name;
import ru.lanit.at.utils.web.pagecontext.WebPage;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

@Name(value = "Helpdesk с авторизацией")
public class HelpdeskMainPageWithAuth extends WebPage {

    @Name("поле Search")
    private SelenideElement searchField = $(By.id("search_query"));

    @Name("кнопка Go")
    private SelenideElement goButton = $x("//nav//button[@type='submit']");

    @Name("карточка Save Query")
    private SelenideElement saveQueryCard= $x("//div[@id='headingTwo']/h5/button[@type='button']");

    @Name("поле Query Name")
    private SelenideElement queryNameField = $(By.id("id_title"));

    @Name("кнопка Save Query")
    private SelenideElement saveQueryButton = $x("//input[@value='Save Query']");

    @Name("карточка Use Saved Query")
    private SelenideElement useSavedQueryCard = $x("//div[@id='headingThree']/h5/button[@type='button']");

    @Name("список Query")
    private SelenideElement savedQuerySelect = $(By.id("id_query_selector"));

    @Name("кнопка Run Query")
    private SelenideElement runQueryButton = $x("//input[@value='Run Query']");
}