package pages;

import io.qameta.allure.Step;
import models.Dictionaries;
import models.Ticket;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

/** Страница отдельного тикета (авторизированный пользователь) */
public class TicketPage extends HelpdeskBasePage {

    /* Верстка страницы может измениться, поэтому для таблиц вместо индексов строк и столбцов лучше использовать
       более универсальные локаторы, например поиск по тексту + parent, following-sibling и другие.

       Текст тоже может измениться, но в этом случае элемент не будет найден и тест упадет,
       а ошибку можно будет легко локализовать и исправить.
       В случае изменений ячеек таблицы, локатор будет продолжать работать, но будет указывать на другой элемент,
       поведение теста при этом изменится непредсказуемым образом и ошибку будет сложно найти. */
    private WebElement dueDate = driver.findElement(By.xpath("//th[text()='Due Date']/following-sibling::td[1]"));

    private WebElement title = driver.findElement(By.xpath("//th[contains(text(), 'Queue:')]/h3"));
    private WebElement queue = driver.findElement(By.xpath("//th[contains(text(), 'Queue:')]"));
    private WebElement email = driver.findElement(By.xpath("//th[text()='Submitter E-Mail']/following-sibling::td[1]"));
    private WebElement priority = driver.findElement(By.xpath("//th[text()='Priority']/following-sibling::td[1]"));
    private WebElement description = driver.findElement(By.xpath("//td[@id='ticket-description']/p"));

    @Step("Проверить значение полей на странице тикета")
    public void checkTicket(Ticket ticket) {
        Assert.assertEquals(getTicketQueue(), Dictionaries.getQueue(ticket.getQueue()), "Очередь тикета не соответствует");
        Assert.assertTrue(getTicketTitle().contains(ticket.getTitle()), "Имя тикета не соответствует");
        Assert.assertEquals(getTicketDescription(), ticket.getDescription(), "Описание тикета не соответствует");
        Assert.assertEquals(getTicketPriority(), Dictionaries.getPriority(ticket.getPriority()), "Приоритет тикета не соответствует");
        Assert.assertEquals(getTicketEmail(), ticket.getSubmitter_email(), "Почта тикета не соответствует");
    }

    @Step("Получить очередь тикета")
    public String getTicketQueue() {
        String queueText = queue.getText();
        String queueName = queueText.substring(queueText.indexOf("Queue: ") + 7, queueText.indexOf("\nEdit"));;
        return queueName;
    }

    @Step("Получить заголовок тикета")
    public String getTicketTitle() {
        String titleText = title.getText();
        String titleName = titleText.substring(titleText.indexOf(" ") + 1, titleText.indexOf("[") - 1);;

        return titleName;
    }

    @Step("Получить описание тикета")
    public String getTicketDescription() {
        return description.getText();
    }

    @Step("Получить приоритет тикета")
    public String getTicketPriority() {
        return priority.getText();
    }

    @Step("Получить почту тикета")
    public String getTicketEmail() {
        return email.getText();
    }
}
