package dev.moon.programming.quotes.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.time.LocalDateTime;


public record Quote(Integer id, String text, String author,
                    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
                    LocalDateTime createdDate) implements Serializable {
}

