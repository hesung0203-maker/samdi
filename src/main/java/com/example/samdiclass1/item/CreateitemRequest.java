package com.example.samdiclass1.item;

public record CreateitemRequest(
        String name,
        String type,
        int attackPower,
        int durability
) {
}