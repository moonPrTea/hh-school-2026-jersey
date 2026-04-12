import dev.moon.programming.quotes.controllers.QuoteResource;
import dev.moon.programming.quotes.dao.QuoteDao;
import dev.moon.programming.quotes.dto.CreateQuote;
import dev.moon.programming.quotes.dto.QuoteStats;
import dev.moon.programming.quotes.model.Quote;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.Response;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;


public class QuoteResourceTest extends JerseyTest {

  private QuoteDao quoteDao;

  @Override
  protected Application configure() {
    quoteDao = new QuoteDao();
    quoteDao.clearQuoteDb();

    return new ResourceConfig().register(new QuoteResource(quoteDao));
  }

  @BeforeEach
  public void prepareData() {
    quoteDao.clearQuoteDb();
  }

  @Test
  public void testCreateQuoteSuccessfully() {
    CreateQuote createQuote = new CreateQuote("So if you want to go fast, if you want to get done quickly, if you want your code to be easy to write, make it easy to read", "Robert C. Martin");

    Response response = target("/quote")
            .request().post(Entity.json(createQuote));

    assertEquals(200, response.getStatus());
  }

  @Test
  public void testGetQuoteByIdSuccessfully() {
    Response response = target("/quote/2")
            .request().get();
    Quote newQuote = response.readEntity(Quote.class);

    assertEquals(200, response.getStatus());
    assertEquals(2, newQuote.id());
    assertEquals("Jamie Zawinski", newQuote.author());
    assertEquals("Some people, when confronted with a problem, think \"I know, I'll use regular expressions.\" Now they have two problems", newQuote.text());
  }


  @Test
  public void testGetAllQuotes() {
    Response response = target("/quote")
            .request().get();
    Quote[] allQuotes = response.readEntity(Quote[].class);

    assertEquals(200, response.getStatus());
    assertNotNull(allQuotes);
    assertEquals(3, allQuotes.length);
  }

  @Test
  public void testGetQuoteByIdShouldRaiseNotFoundStatus() {
    Response response = target("/quote/100")
            .request().get();
    Map<String, String> errorJson = response.readEntity(new GenericType<Map<String, String>>() {});

    assertEquals(404, response.getStatus());
    assertEquals("It seems that quote with id: 100 doesn't exist", errorJson.get("message"));
  }

  @Test
  public void testQuoteStatsSuccessfully() {
    Response response = target("/quote/stats")
            .request().get();
    QuoteStats quoteStats = response.readEntity(QuoteStats.class);

    assertEquals(200, response.getStatus());
    assertNotNull(quoteStats);
    assertNotNull(quoteStats.newestQuote());
    assertNotNull(quoteStats.oldestQuote());
    assertEquals(3, quoteStats.countQuotes());
  }


  @Test
  public void testDeleteQuoteWithId() {
    Response response = target("/quote/3")
            .request().delete();

    Response statsResponse = target("/quote/stats")
            .request().get();
    QuoteStats quoteStats = statsResponse.readEntity(QuoteStats.class);

    assertEquals(200, response.getStatus());

    assertEquals(2, quoteStats.countQuotes());
  }

  @Test
  public void testGetAllQuotesReturnsEmptyListWhenAllDataDeleted() {
    deleteQuoteById(1);
    deleteQuoteById(2);
    deleteQuoteById(3);

    Response response = target("/quote")
            .request().get();
    Quote[] allQuotes = response.readEntity(Quote[].class);

    assertEquals(200, response.getStatus());
    assertEquals(0, allQuotes.length);
  }


  private void deleteQuoteById(int id) {
    Response response = target("/quote/" + id)
            .request().delete();

    assertEquals(200, response.getStatus());
  }

}

