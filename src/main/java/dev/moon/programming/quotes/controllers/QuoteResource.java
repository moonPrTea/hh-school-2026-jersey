package dev.moon.programming.quotes.controllers;

import dev.moon.programming.quotes.dao.QuoteDao;
import dev.moon.programming.quotes.dto.CreateQuote;
import dev.moon.programming.quotes.model.Quote;
import dev.moon.programming.quotes.dto.QuoteStats;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/quote")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class QuoteResource {
    private static QuoteDao quoteDao = new QuoteDao();

    public QuoteResource() {
        this(new QuoteDao());
    }

    public QuoteResource(QuoteDao quoteDao) {
        this.quoteDao = quoteDao;
    }

    @Path("/{id}")
    @GET
    public Response getQuote(@PathParam("id") int id) {
        Quote quote = quoteDao.getQuoteWithID(id);

        if (quote == null) {
            Map<String, String> errorJson = new HashMap<>(Map.of(
                    "message", String.format("It seems that quote with id: %s doesn't exist", id)
            ));

            return Response
                    .status(Response.Status.NOT_FOUND)
                    .entity(errorJson).build();
        }

        return Response.ok(quote).build();
    }

    @GET
    public List<Quote> getAllQuotes() {
        return quoteDao.getAllQuotes();
    }


    @Path("/stats")
    @GET
    public QuoteStats getQuoteStats() {
        return quoteDao.getQuoteStats();
    }

    @POST
    public Quote addQuote(CreateQuote createQuote) {
        return quoteDao.addQuote(createQuote);
    }


    @Path("/{id}")
    @DELETE
    public Response deleteQuote(@PathParam("id") int id) {
        boolean successDelete = quoteDao.deleteQuote(id);

        if (!successDelete) {
            Map<String, String> errorJson = new HashMap<>(Map.of(
                    "message", String.format("Quote with id: %s was not found", id)
            ));

            return Response
                    .status(Response.Status.NOT_FOUND)
                    .entity(errorJson).build();
        }

        return Response
                .status(Response.Status.OK)
                .entity("Quote was successfully deleted").build();
    }

}

