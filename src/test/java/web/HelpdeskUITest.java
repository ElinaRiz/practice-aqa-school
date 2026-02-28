package web;

import elements.MainMenu;
import io.qameta.allure.Step;
import models.Dictionaries;
import models.Ticket;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.concurrent.TimeUnit;

public class HelpdeskUITest {

    private WebDriver driver;
    private Ticket ticket;

    @BeforeClass
    public void setup() throws IOException {
        loadProperties();
        setupDriver();
    }

    @Step("Загрузить конфигурацилнные файлы")
    private void loadProperties() throws IOException {
        // Читаем конфигурационные файлы в System.properties
        System.getProperties().load(ClassLoader.getSystemResourceAsStream("config.properties"));
        System.getProperties().load(ClassLoader.getSystemResourceAsStream("user.properties"));
    }

    @Step("Создать экземпляр драйвера")
    private void setupDriver() {
        System.setProperty("webdriver.chrome.driver", "C:\\driver\\ChromeDriver\\chromedriver.exe");
        // Создание экземпляра драйвера
        driver = new ChromeDriver();
        // Устанавливаем размер окна браузера, как максимально возможный
        driver.manage().window().maximize();
        // Установим время ожидания для поиска элементов
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        // Установить созданный драйвер для поиска в веб-страницах
        AbstractPage.setDriver(driver);
    }

    @Test
    public void createTicketTest() {
        driver.get(System.getProperty("base.uri"));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        MainMenu mainMenu = new MainMenu(driver);
        mainMenu.clickOnNewTicketButton();

        ticket = buildNewTicket();
        CreateTicketPage createTicketPage = new CreateTicketPage(driver);
        createTicketPage.createTicket(ticket);

        ViewPage viewPage = new ViewPage();
        viewPage.checkTicket(ticket);
        viewPage.saveId(ticket);

        mainMenu.clickOnLogInButton();

        LoginPage loginPage = new LoginPage();
        loginPage.login(System.getProperty("username"), System.getProperty("password"));

        mainMenu.searchTicket(ticket);

        TicketsPage ticketsPage = new TicketsPage();
        ticketsPage.openTicket(ticket);

        TicketPage ticketPage = new TicketPage();
        ticketPage.checkTicket(ticket);
    }

    private Ticket buildNewTicket() {
        Ticket ticket = new Ticket();
        ticket.setQueue(2);
        ticket.setTitle("Тест 01032026");
        ticket.setDescription("Тестирование пользовательского интерфейса");
        ticket.setPriority(2);
        ticket.setDue_date(String.valueOf(LocalDate.now()));
        ticket.setSubmitter_email("usertest@gmail.com");

        return ticket;
    }

    @AfterTest
    public void close() {
        if (driver != null) {
            // Закрываем одно текущее окно браузера
            driver.close();
            // Закрываем все открытые окна браузера, завершаем работу браузера, освобождаем ресурсы
            driver.quit();
        }
    }
}
