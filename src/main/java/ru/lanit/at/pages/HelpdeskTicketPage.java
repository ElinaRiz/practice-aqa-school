package ru.lanit.at.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import ru.lanit.at.utils.web.annotations.Name;
import ru.lanit.at.utils.web.pagecontext.WebPage;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

@Name(value = "Helpdesk тикет")
public class HelpdeskTicketPage extends WebPage {

    @Name("кнопка Edit")
    private SelenideElement editButton = $x("//button[contains(text(), 'Edit')]");

    @Name("кнопка Attach File(s)")
    private SelenideElement attachFileButton = $(By.id("ShowFileUpload"));

    @Name("загрузка файла через Browse...")
    private SelenideElement fileInput = $x("//div/label[contains(text(), 'Browse...')]/input");

    @Name("кнопка Update This Ticket")
    private SelenideElement updateButton = $x("//button[contains(text(), 'Update This Ticket')]");

    @Name("информация об обновлении Updated")
    private SelenideElement updatedInfo = $x("//div/small/span/span[contains(text(),'now') or contains(text(),'second')]");
}
