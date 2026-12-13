package org.example.projectbackend.controller;

import org.example.projectbackend.entity.Player;
import org.example.projectbackend.service.ExplorationService;
import org.example.projectbackend.service.PlayerService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/exploration")
@CrossOrigin(origins = "http://localhost:4200")
public class ExplorationController
{
    PlayerService playerService;
    ExplorationService explorationService;

    public ExplorationController(PlayerService playerService, ExplorationService explorationService) {
        this.playerService = playerService;
        this.explorationService = explorationService;
    }

    @GetMapping("/ruins")
    public ResponseEntity<?> exploreRuinsImmediate(@AuthenticationPrincipal String username){
        System.out.println("ping");
        Player player= playerService.getPlayer(username);
        if(player.getExplorationPoints()<=0){
            return ResponseEntity.badRequest().body("You don't have enough exploration points");
        }
        return ResponseEntity.ok(explorationService.exploreRuinsImmediate(player));
    }
}
