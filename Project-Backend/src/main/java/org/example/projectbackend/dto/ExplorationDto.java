package org.example.projectbackend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;


public record ExplorationDto (
        @JsonProperty("loot") List<String> loot
        ){}
