package dev.moon.programming.quotes.controllers;

import dev.moon.programming.quotes.dao.QuoteDao;
import dev.moon.programming.quotes.dto.CreateQuote;
import dev.moon.programming.quotes.dto.Quote;
import dev.moon.programming.quotes.dto.QuoteStats;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/quote")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class QuoteResource {
    private static final QuoteDao quoteDao = new QuoteDao();

    @Path("/stats")
    @GET
    public QuoteStats getQuoteStats() {
      return quoteDao.getQuoteStats();
    }


    @Path("/{id}")
    @GET
    public Response getQuote(@PathParam("id") int id) {
        Quote quote = quoteDao.getQuoteWithID(id);
        if (quote == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("It seems that quote with current id doesn't exist").build();
        }
        return Response.ok(quote).build();
    }


    @POST
    public Quote addQuote(CreateQuote createQuote) {
        return quoteDao.addQuote(createQuote);
    }

}
