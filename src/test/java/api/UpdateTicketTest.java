package api;

import model.Status;
import model.Ticket;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

/** Обновление тикета */
public class UpdateTicketTest extends BaseTest {

    @Test
    public void updateTicketTest() {
        Ticket newTicket = buildNewTicket(Status.CLOSED, 2);
        Ticket ticketByPost = createTicket(newTicket);
        updateTicketNegative(ticketByPost);
    }

    private void updateTicketNegative(Ticket ticket) {
        String token = login().getToken();
        Ticket newTicket = buildNewTicket(Status.OPEN, 2);
        given()
                .header("Authorization", "Token " + token)
                    .pathParam("id", ticket.getId())
                    .body(newTicket)
                .when()
                    .put("/api/tickets/{id}")
                .then()
                    .statusCode(422);
    }
}
