package org.example.projectbackend.controller;

import org.example.projectbackend.service.CraftingService;
import org.example.projectbackend.service.PlayerService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/crafting")
@CrossOrigin(origins = "http://localhost:4200")
public class CraftingController {

    PlayerService playerService;
    CraftingService craftingService;

    public CraftingController(PlayerService playerService, CraftingService craftingService) {
        this.playerService = playerService;
        this.craftingService = craftingService;
    }

    @GetMapping("/leather")
    public ResponseEntity<?> getLeather(@AuthenticationPrincipal String username){
        System.out.println("ping");
        return craftingService.makeLeather(playerService.getPlayer(username));
    }
}
