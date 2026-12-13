package org.example.projectbackend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class MaterialInventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    int stick =0;
    int string=0;
    int leather=0;
    int rock=0;

    @OneToOne
    @JoinColumn(name="player_id")
    @JsonIgnore
    private Player player;

}
