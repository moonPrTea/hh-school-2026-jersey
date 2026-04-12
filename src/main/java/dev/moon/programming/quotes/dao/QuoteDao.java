package dev.moon.programming.quotes.dao;

import dev.moon.programming.quotes.dto.CreateQuote;
import dev.moon.programming.quotes.model.Quote;
import dev.moon.programming.quotes.dto.QuoteStats;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class QuoteDao {
  private final static ConcurrentHashMap<Integer, Quote> quoteDb = new ConcurrentHashMap<>();
  private final static AtomicInteger lastId = new AtomicInteger(0);

  public QuoteDao() {
  }

  public void clearQuoteDb() {
    quoteDb.clear();

    quoteDb.put(1, new Quote(1, "The first 90% of the code accounts for the first 90% of the development time.\nThe remaining 10% of the code accounts for the other 90% of the development time", "Tom Cargill",  LocalDateTime.now()));
    quoteDb.put(2, new Quote(2, "Some people, when confronted with a problem, think \"I know, I'll use regular expressions.\" Now they have two problems", "Jamie Zawinski",  LocalDateTime.now()));
    quoteDb.put(3, new Quote(3, "Most good programmers do programming not because they expect to get paid or get adulation by the public, but because it is fun to program", "Linus Torvalds", LocalDateTime.now()));

    lastId.set(3);
  }

  public Quote getQuoteWithID(Integer id) {
    return quoteDb.get(id);
  }

  public Quote addQuote(CreateQuote createQuote) {
    Integer id = lastId.incrementAndGet();

    Quote quote = new Quote(id, createQuote.text(), createQuote.author(), LocalDateTime.now());
    quoteDb.put(id, quote);

    return quote;
  }

  public QuoteStats getQuoteStats() {
    if (quoteDb.isEmpty()) {
      return new QuoteStats(null, null, 0);
    }

    Quote newestQuote = quoteDb.values()
            .stream().max(Comparator.comparing(Quote::createdDate))
            .orElse(null);

    Quote oldestQuote = quoteDb.values()
            .stream().min(Comparator.comparing(Quote::createdDate))
            .orElse(null);

    Integer countQuotes = quoteDb.size();

    return new QuoteStats(newestQuote, oldestQuote, countQuotes);
  }

  public List<Quote> getAllQuotes() {
    return quoteDb.values().stream()
            .sorted(Comparator.comparing(Quote::author, String.CASE_INSENSITIVE_ORDER))
            .toList();
  }

  public boolean deleteQuote(Integer id) {
    return quoteDb.remove(id) != null;
  }
}
