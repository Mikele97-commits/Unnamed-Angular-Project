package org.example.projectbackend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public record MaterialInventoryDto(
        @JsonProperty("inventoryList")Map<String, Integer> inventoryList
        )
{}
