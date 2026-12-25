package org.example.projectbackend.service;

import org.example.projectbackend.entity.Player;
import org.example.projectbackend.repository.PlayerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class CraftingService {

    InventoryService inventoryService;
    PlayerRepository playerRepository;

    public CraftingService(PlayerRepository playerRepository,InventoryService inventoryService) {
        this.inventoryService = inventoryService;
        this.playerRepository = playerRepository;
    }
    public ResponseEntity<String> makeLeather(Player player){
        Map<String,Integer> materials= player.getMaterialInventory().getMaterials();
        if(materials==null){
            return ResponseEntity.badRequest().body("Inventory error");
        }

        if(materials.get("RatHide")<2||materials.get("RatHide")==null){
            return ResponseEntity.badRequest().body("Not enough rat hide");
        }

        if(materials.get("Rock")<4||materials.get("Rock")==null){
            return ResponseEntity.badRequest().body("Not enough rock");
        }
        if(materials.get("String")<1||materials.get("String")==null){
            return ResponseEntity.badRequest().body("Not enough string");
        }

        List<String> materialNames = new ArrayList<>(List.of("RatHide","RatHide","Rock","Rock","Rock","Rock","String"));
        inventoryService.removeMaterial(player,materialNames);
        List<String> leather=new ArrayList<>(List.of("Leather"));
        inventoryService.addMaterial(player,leather);
        playerRepository.save(player);

        return  ResponseEntity.ok().body("Leather created");
    }
}
