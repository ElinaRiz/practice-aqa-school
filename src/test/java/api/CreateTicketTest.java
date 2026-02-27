package api;

import model.Status;
import model.Ticket;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

/** Создание и проверка тикета */
public class CreateTicketTest extends BaseTest {
    @Test
    public void createTicketTest() {
        Ticket newTicket = buildNewTicket(Status.OPEN, 2);
        Ticket ticketByPost = createTicket(newTicket);

        Ticket ticketByGet = getTicket(ticketByPost.getId());
        Assert.assertEquals(ticketByPost, ticketByGet);
    }

    protected Ticket getTicket(int id) {
        String token = login().getToken();
        return given()
                    .header("Authorization", "Token " + token)
                    .pathParam("id", id)
                .when()
                    .get("/api/tickets/{id}")
                .then()
                    .statusCode(200)
                    .extract().body()
                    .as(Ticket.class);
    }
}
