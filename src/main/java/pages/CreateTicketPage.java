package pages;

import io.qameta.allure.Step;
import models.Dictionaries;
import models.Ticket;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

/** Страница создания тикета */
public class CreateTicketPage extends HelpdeskBasePage {

    @FindBy(id = "id_queue")
    private WebElement selectQueue;

    @FindBy(id = "id_title")
    private WebElement inputProblem;

    @FindBy(id = "id_body")
    private WebElement inputDescription;

    @FindBy(id = "id_priority")
    private WebElement selectPriority;

    @FindBy(id = "id_due_date")
    private WebElement inputDueDate;

    @FindBy(id = "id_submitter_email")
    private WebElement inputEmail;

    @FindBy(css = "[type='submit']")
    private WebElement submitTicketButton;

    public CreateTicketPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @Step("Создать тикет")
    public CreateTicketPage createTicket(Ticket ticket) {
        setSelectQueue(Dictionaries.getQueue(ticket.getQueue()));
        setInputProblem(ticket.getTitle());
        setInputDescription(ticket.getDescription());
        setSelectPriority(Dictionaries.getPriority(ticket.getPriority()));
        setInputDueDate(ticket.getDue_date());
        setInputEmail(ticket.getSubmitter_email());

        clickOnSubmitButton();
        return this;
    }

    @Step("Выбрать очередь: {text}")
    public void setSelectQueue(String text) {
        new Select(selectQueue).selectByVisibleText(text);
    }

    @Step("Ввести имя проблемы: {text}")
    public void setInputProblem(String text) {
        inputProblem.sendKeys(text);
    }

    @Step("Ввести описание проблемы: {text}")
    public void setInputDescription(String text) {
        inputDescription.sendKeys(text);
    }

    @Step("Выбрать приоритет: {text}")
    public void setSelectPriority(String text) {
        new Select(selectPriority).selectByVisibleText(text);
    }

    @Step("Ввести дату: {text}")
    public void setInputDueDate(String text) {
        inputDueDate.sendKeys(text);
    }

    @Step("Ввести почту: {text}")
    public void setInputEmail(String text) {
        inputEmail.sendKeys(text);
    }

    @Step("Нажать на кнопку создания тикета")
    public void clickOnSubmitButton() {
        submitTicketButton.click();
    }
}
