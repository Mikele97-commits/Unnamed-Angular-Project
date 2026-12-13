package org.example.projectbackend.entity.items;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class Material extends ItemTemplate {

    protected Material(){};
    public Material(String name,  int price) {
        super(name, "material", price,0);
    }
}

