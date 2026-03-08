package ru.lanit.at.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import ru.lanit.at.utils.web.annotations.Name;
import ru.lanit.at.utils.web.pagecontext.WebPage;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

@Name(value = "Helpdesk редактирование тикета")
public class HelpdeskUpdateTicketPage extends WebPage {

    @Name("поле Description")
    private SelenideElement descriptionField = $(By.id("id_description"));

    @Name("кнопка Save Changes")
    private SelenideElement saveButton = $x("//fieldset/div/input");
}
