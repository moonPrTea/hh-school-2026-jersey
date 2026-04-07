package dev.moon.programming.quotes.dto;

import dev.moon.programming.quotes.model.Quote;

import java.io.Serializable;

public record QuoteStats(Quote newestQuote, Quote oldestQuote,
                         Integer countQuotes) implements Serializable {
}

