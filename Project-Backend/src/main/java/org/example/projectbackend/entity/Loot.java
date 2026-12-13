package org.example.projectbackend.entity;

import org.example.projectbackend.entity.items.ItemTemplate;

public class Loot {
    public ItemTemplate item;
    public double chance;

    public Loot(ItemTemplate item, double chance) {
        this.item = item;
        this.chance = chance;
    }
}
