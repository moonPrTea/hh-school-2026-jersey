package dev.moon.programming.quotes.dto;

import java.io.Serializable;

public record QuoteStats(Quote newestQuote, Quote oldestQuote,
                         Integer countQuotes) implements Serializable {
}
