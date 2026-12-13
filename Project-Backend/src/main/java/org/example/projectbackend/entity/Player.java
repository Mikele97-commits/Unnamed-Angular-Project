package org.example.projectbackend.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.projectbackend.entity.items.Armor;
import org.example.projectbackend.entity.items.Weapon;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int currEnergy=100;
    private int maxEnergy=100;

    private int baseDmg=5;

    private int armor=0;

    private int strength =5;
    private int endurance =5;
    private int perception =5;
    private int speed =5;
    private int dexterity =5;
    private int luck=5;

    private int baseHP=50;
    private int finalHP=baseHP+5*endurance;
    private int currentHP=finalHP;

    private int lvl=1;
    private int currentExp=0;
    private int nxtLvlExp = 100*(int)Math.pow(lvl, 1.5);

    private int questPoints = 12;
    private int dungPoints= 12;

    private int gold=0;

    private int maxExplorationPoints=20;
    private int explorationPoints=20;

    @OneToOne
    @JoinColumn(name = "equipped_weapon_id")
    private Inventory equippedWeapon;

    @OneToOne
    @JoinColumn(name = "equipped_armor_id")
    private Inventory equippedArmor;

    @OneToOne(mappedBy = "player")
    User user;

    @OneToOne(mappedBy = "player", cascade = CascadeType.ALL, orphanRemoval = true)
    private  MaterialInventory materialInventory= new MaterialInventory();

    public void setMaterialInventory(MaterialInventory inventory) {
        this.materialInventory = inventory;
        inventory.setPlayer(this);
    }

    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL, orphanRemoval = true)
    private  List<Inventory> inventory = new ArrayList<>();



    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL)
    private List<FightResult> fightResults = new ArrayList<>();


    public Player() {
        this.materialInventory=new MaterialInventory();
    }
}


