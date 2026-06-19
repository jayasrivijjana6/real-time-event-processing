package com.eventprocessing.model;

public record Event(
        String id,
        String userId,
        String type,
        long timestamp,
        String payload
) {
}