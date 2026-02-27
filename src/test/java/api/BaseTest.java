package api;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import model.AuthToken;
import model.Status;
import model.Ticket;
import org.testng.annotations.BeforeClass;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static io.restassured.RestAssured.given;

/** Абстрактный класс, содержащий общие для всех тестов методы */
public abstract class BaseTest {
    @BeforeClass
    public void prepare() throws IOException {
        System.getProperties().load(ClassLoader.getSystemResourceAsStream("config.properties"));

        String baseUri = System.getProperty("base.uri");
        if (baseUri == null || baseUri.isEmpty()) {
            throw new RuntimeException("В файле \"config.properties\" отсутствует значение \"base.uri\"");
        }

        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setBaseUri(baseUri)
                .setAccept(ContentType.JSON)
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();

        RestAssured.filters(new ResponseLoggingFilter());
    }

    protected AuthToken login() {
        String username = System.getProperty("username");
        String password = System.getProperty("password");

        AuthToken authToken = new AuthToken();
        authToken.setUsername(username);
        authToken.setPassword(password);

        return given()
                    .body(authToken)
                .when()
                    .post("/api/login")
                .then()
                    .statusCode(200)
                    .extract().body()
                    .as(AuthToken.class);
    }

    protected Ticket buildNewTicket(Status status, int priority) {
        Ticket ticket = new Ticket();
        ticket.setDue_date(String.valueOf(LocalDate.now()));
        ticket.setAssigned_to("admin");
        ticket.setTitle("Ticket for Postman");
        ticket.setCreated(String.valueOf(LocalDateTime.now()));
        ticket.setModified(String.valueOf(LocalDateTime.now()));
        ticket.setSubmitter_email("user_postman@example.com");
        ticket.setStatus(status.getCode());
        ticket.setOn_hold(true);
        ticket.setDescription("Тикет с Rest Assured");
        ticket.setResolution("string");
        ticket.setPriority(priority);
        ticket.setSecret_key("string");
        ticket.setQueue(2);
        return ticket;
    }

    protected Ticket createTicket(Ticket ticket) {
        return given()
                    .body(ticket)
                .when()
                    .post("/api/tickets")
                .then()
                    .statusCode(201)
                    .extract().body()
                    .as(Ticket.class);
    }
}
