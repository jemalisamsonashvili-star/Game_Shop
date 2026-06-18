package com.gamestore.util;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class OrderNumberGenerator {

    private final AtomicLong counter = new AtomicLong(1);

    public String generate() {
        String year = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy"));
        long seq = counter.getAndIncrement();
        return String.format("GS-%s-%06d", year, seq);
    }
}
