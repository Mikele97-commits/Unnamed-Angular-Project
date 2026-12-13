package org.example.projectbackend.service;

import org.example.projectbackend.dto.ExplorationDto;
import org.example.projectbackend.entity.Loot;
import org.example.projectbackend.entity.Player;
import org.example.projectbackend.entity.items.ItemTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class ExplorationService {

    PlayerService playerService;
    InventoryService inventoryService;
    LootService lootService;

    public ExplorationService(PlayerService playerService, InventoryService inventoryService, LootService lootService) {
        this.playerService = playerService;
        this.inventoryService = inventoryService;
        this.lootService = lootService;
    }

    public ExplorationDto exploreRuinsImmediate(Player player) {
        List<String> lootNames = new ArrayList<>();
        List<Loot> list=lootService.ruinsExplorationLoot();
        List<ItemTemplate> lootedItems=new ArrayList<>();
        int numberOfRolls= ThreadLocalRandom.current().nextInt(2,  6);
        for(int i=0;i<numberOfRolls;i++){
            double roll=Math.random();
            double cumulative=0;
            for(Loot loot:list){
                cumulative+=loot.chance;
                if(cumulative>roll){
                    lootedItems.add(loot.item);
                    break;
                }
            }
        }
        for(ItemTemplate loot:lootedItems){
            lootNames.add(loot.getName());
        }
        inventoryService.addMaterial(player, lootNames);
        System.out.println("LOOTED ITEMS: "+lootNames);

        return new ExplorationDto(lootNames);
    }

}
