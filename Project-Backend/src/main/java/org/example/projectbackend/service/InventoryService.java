package org.example.projectbackend.service;

import org.example.projectbackend.dto.MaterialInventoryDto;
import org.example.projectbackend.entity.Inventory;
import org.example.projectbackend.entity.MaterialInventory;
import org.example.projectbackend.entity.Player;
import org.example.projectbackend.entity.items.Armor;
import org.example.projectbackend.entity.items.ItemTemplate;
import org.example.projectbackend.entity.items.Material;
import org.example.projectbackend.entity.items.Weapon;
import org.example.projectbackend.repository.*;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class InventoryService {
    private final PlayerRepository playerRepository;
    UserRepository userRepository;
        ItemTemplateRepository itemTemplateRepository;
        InventoryRepository inventoryRepository;
        PlayerService playerService;
        MaterialInventoryRepository materialInventoryRepository;
        public InventoryService(MaterialInventoryRepository materialInventoryRepository, PlayerService playerService, InventoryRepository inventoryRepository, UserRepository userRepository, ItemTemplateRepository itemTemplateRepository, PlayerRepository playerRepository) {
            this.inventoryRepository = inventoryRepository;
            this.userRepository = userRepository;
            this.itemTemplateRepository = itemTemplateRepository;
            this.playerService = playerService;
            this.playerRepository = playerRepository;
            this.materialInventoryRepository = materialInventoryRepository;
        }

        public List<Inventory> getInventory(String username){
            return playerService.getPlayer(username).getInventory();
        }

    public MaterialInventoryDto getMaterialInventory(String username){
        MaterialInventory materialInventory= playerService.getPlayer(username).getMaterialInventory();
        Map<String, Integer> map=materialInventory.getMaterials();
        return new MaterialInventoryDto(map);
    }

        public void equipItem(String username,int itemId){
            Player player = playerService.getPlayer(username);
            Inventory inventory = inventoryRepository.findById(itemId).orElse(null);
            String type = inventory.getType();
            if(inventoryRepository.findByPlayerAndTypeAndEquippedTrue(player,type).isEmpty()){
                inventory.setEquipped(true);
                inventoryRepository.save(inventory);
            }else {
                Inventory nowEquipped=inventoryRepository.findByPlayerAndTypeAndEquippedTrue(player,type).get();
                nowEquipped.setEquipped(false);
                inventory.setEquipped(true);
                inventoryRepository.save(nowEquipped);
                inventoryRepository.save(inventory);
            }
            if(type.equals("armor")){
                player.setEquippedArmor(inventory);
            } else if (type.equals("weapon")) {
                player.setEquippedWeapon(inventory);
            }
            playerRepository.save(player);

        }

        public void unequipItem(String username,int itemId){
            Player player = playerService.getPlayer(username);

            Inventory inventory = inventoryRepository.findById(itemId).orElse(null);
            String type = inventory.getType();
            if(type.equals("armor")){
                player.setEquippedArmor(null);
            } else if (type.equals("weapon")) {
                player.setEquippedWeapon(null);
            }
            inventory.setEquipped(false);
            playerRepository.save(player);
        }

        public String addItem(Player player,ItemTemplate itemTemplate){
            Inventory inventoryItem = new Inventory();
            inventoryItem.setTemplateId(Math.toIntExact(itemTemplate.getId()));
            inventoryItem.setPlayer(player);
            inventoryItem.setName(itemTemplate.getName());
            inventoryItem.setType(itemTemplate.getType());
            inventoryItem.setLvl(itemTemplate.getLvl());
            inventoryItem.setPrice(itemTemplate.getPrice());
            if(itemTemplate instanceof Armor){
                inventoryItem.setFinalArmor(((Armor) itemTemplate).getArmor());
            }
            if(itemTemplate instanceof Weapon){
                inventoryItem.setFinalMinDmg(((Weapon) itemTemplate).getMinDmg());
                inventoryItem.setFinalMaxDmg(((Weapon) itemTemplate).getMaxDmg());
            }
            player.getInventory().add(inventoryItem);
            playerRepository.save(player);
            if(inventoryItem.getType().equals("material")){
                return itemTemplate.getName();
            }
            return itemTemplate.getName()+" +0";
        }

        public String addItem(String username, int templateId){
            Player player = playerService.getPlayer(username);
            Inventory inventoryItem = new Inventory();
            ItemTemplate itemTemplate = itemTemplateRepository.findById(templateId).orElse(null);
            inventoryItem.setTemplateId(templateId);
            inventoryItem.setPlayer(player);
            inventoryItem.setName(itemTemplate.getName());
            inventoryItem.setType(itemTemplate.getType());
            inventoryItem.setLvl(itemTemplate.getLvl());
            inventoryItem.setPrice(itemTemplate.getPrice());
            if(itemTemplate instanceof Armor){
                inventoryItem.setFinalArmor(((Armor) itemTemplate).getArmor());
            }
            if(itemTemplate instanceof Weapon){
                inventoryItem.setFinalMinDmg(((Weapon) itemTemplate).getMinDmg());
                inventoryItem.setFinalMaxDmg(((Weapon) itemTemplate).getMaxDmg());
            }
            player.getInventory().add(inventoryItem);
            playerRepository.save(player);
            return itemTemplate.getName()+" +0";
        }

        public void addMaterial(Player player,List<String> materialNames){
            MaterialInventory materialInventory = player.getMaterialInventory();
            for(String name : materialNames){
                materialInventory.getMaterials().merge(name, 1, Integer::sum);
            }
            playerRepository.save(player);
        }

        public void removeMaterial(Player player,List<String> materialNames){
        MaterialInventory materialInventory = player.getMaterialInventory();
        for(String name : materialNames){
            materialInventory.getMaterials().merge(name, -1, Integer::sum);
        }
        playerRepository.save(player);
    }


}
