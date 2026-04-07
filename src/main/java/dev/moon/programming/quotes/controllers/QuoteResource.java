package dev.moon.programming.quotes.controllers;

import dev.moon.programming.quotes.dao.QuoteDao;
import dev.moon.programming.quotes.dto.CreateQuote;
import dev.moon.programming.quotes.model.Quote;
import dev.moon.programming.quotes.dto.QuoteStats;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/quote")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class QuoteResource {
    private static final QuoteDao quoteDao = new QuoteDao();


    @Path("/{id}")
    @GET
    public Response getQuote(@PathParam("id") int id) {
        Quote quote = quoteDao.getQuoteWithID(id);

        if (quote == null) {
            return Response
                    .status(Response.Status.NOT_FOUND)
                    .entity(String.format("It seems that quote with id: %s doesn't exist", id)).build();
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
            return Response
                    .status(Response.Status.NOT_FOUND)
                    .entity(String.format("Quote with id: %s was not found", id)).build();
        }

        return Response
                .status(Response.Status.OK)
                .entity("Quote was successfully deleted").build();
    }

}

