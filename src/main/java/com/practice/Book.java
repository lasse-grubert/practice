package com.practice;

public record Book(
        java.util.UUID id,
        String title,
        String author,
        Integer year
) {
}
