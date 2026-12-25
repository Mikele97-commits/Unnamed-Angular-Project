package org.example.projectbackend.repository;

import org.example.projectbackend.entity.MaterialInventory;
import org.example.projectbackend.entity.Monster;
import org.example.projectbackend.entity.Player;
import org.example.projectbackend.entity.User;
import org.example.projectbackend.entity.items.Armor;
import org.example.projectbackend.entity.items.Material;
import org.example.projectbackend.entity.items.Weapon;
import org.example.projectbackend.service.PlayerService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class FillTemplates implements ApplicationRunner {

    private final PlayerRepository playerRepository;
    PlayerService playerService;
    PasswordEncoder passwordEncoder;
    MonsterRepository monsterRepository;
    WeaponTemplateRepository weaponTemplateRepository;
    ArmorTemplateRepository armorTemplateRepository;
    UserRepository userRepository;
    MaterialRepository materialRepository;


    public FillTemplates(MaterialRepository materialRepository, PasswordEncoder passwordEncoder, UserRepository userRepository, ArmorTemplateRepository armorTemplateRepository, MonsterRepository monsterRepository, WeaponTemplateRepository weaponTemplateRepository, PlayerService playerService, PlayerRepository playerRepository){
        this.monsterRepository = monsterRepository;
        this.weaponTemplateRepository=weaponTemplateRepository;
        this.userRepository = userRepository;
        this.armorTemplateRepository=armorTemplateRepository;
        this.passwordEncoder = passwordEncoder;
        this.materialRepository=materialRepository;
        this.playerService = playerService;
        this.playerRepository = playerRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if(monsterRepository.count() == 0) {
            monsterRepository.save(new Monster("Rat", "Sewer", 1, 4, 5, 5, 2, 3, 5, 5, 7, 2, 30, 5, 20));
        }

        if(weaponTemplateRepository.count() == 0) {
            weaponTemplateRepository.save(new Weapon("Dagger", 5, 1,1,2));
            weaponTemplateRepository.save(new Weapon("Long dagger", 10, 3,3,5));
        }

        if(armorTemplateRepository.count() == 0) {
            armorTemplateRepository.save(new Armor("Rags", 5 ,1,5));
        }

        if(userRepository.count() == 0) {
            userRepository.save(new User("admin", passwordEncoder.encode("admin123"), "admin@o2.pl","ADMIN"));
            Player player = playerService.getPlayer("admin");
            player.setMaterialInventory(new MaterialInventory());
            playerRepository.save(player);
        }

        if(materialRepository.count() == 0) {
            materialRepository.save(new Material("RatHide", 5));
            materialRepository.save(new Material("Leather", 30));
            materialRepository.save(new Material("Stick", 1));
            materialRepository.save(new Material("Rock", 3));
            materialRepository.save(new Material("String", 5));
        }
    }

}
