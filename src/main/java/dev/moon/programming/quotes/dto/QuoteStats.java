package dev.moon.programming.quotes.dto;

import dev.moon.programming.quotes.model.Quote;


public record QuoteStats(Quote newestQuote, Quote oldestQuote,
                         Integer countQuotes) {
}

