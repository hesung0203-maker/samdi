package com.example.samdiclass1.item;

public record RemResponse(
        String name,
        String type,
        int attackPower,
        int durability,
        int enhanceLevel
) {
    public static RemResponse of(Item item){
        return new RemResponse(
                item.getName(),
                item.getType(),
                item.getAttackPower(),
                item.getDurability(),
                item.getEnhanceLevel()
        );
}
}
