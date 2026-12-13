package org.example.projectbackend.service;

import org.example.projectbackend.entity.Loot;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LootService {
    ItemTemplateService itemTemplateService;

    public LootService(ItemTemplateService itemTemplateService) {
        this.itemTemplateService = itemTemplateService;
    }

    public List<Loot> ruinsExplorationLoot() {
        Loot rock=new Loot(itemTemplateService.getItemByName("Rock"), 0.4);
        Loot stick=new Loot(itemTemplateService.getItemByName("Stick"), 0.4);
        Loot string=new Loot(itemTemplateService.getItemByName("String"), 0.2);
        return List.of(rock,stick,string);
    }
}

