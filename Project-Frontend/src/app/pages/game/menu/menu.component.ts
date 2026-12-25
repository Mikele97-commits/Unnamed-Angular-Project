import {Component, inject, OnInit, signal} from '@angular/core';
import {FormsModule} from '@angular/forms';
import {AuthService} from '../../../core/auth/auth.service';
import {HttpClient} from '@angular/common/http';
import {TrainingResponseDto} from '../../../models/trainingResponse.model';
import {TrainingStatsDto} from '../../../models/TrainingStats.model';
import {PlayerStateService} from '../../../core/services/player-state.service';
import {InventoryService} from '../../../core/services/inventory-service';
import {Tab, Tabs, TabList, TabPanel, TabContent} from '@angular/aria/tabs';
import { KeyValuePipe, NgOptimizedImage } from '@angular/common';


@Component({
  selector: 'menu',
  imports: [FormsModule, TabList, Tab, Tabs, TabPanel, TabContent, KeyValuePipe, NgOptimizedImage],
  templateUrl: 'menu.component.html',
  styleUrl: 'menu.component.css',
})
export class MenuComponent implements OnInit {
  authService = inject(AuthService);
  http = inject(HttpClient);
  playerState = inject(PlayerStateService);
  inventoryService = inject(InventoryService);
  selectedTab = 'Equipment';

  logout() {
    this.authService.logout();
  }

  equipItem(itemId: number) {
    this.http.post('/api/inventory/equipItem', itemId).subscribe({
      next: () => {
        this.refresh();
      },
    });
  }

  unequipItem(itemId: number) {
    this.http.post('/api/inventory/unequipItem', itemId).subscribe({
      next: (data) => {
        console.log(data);
        this.refresh();
      },
    });
  }

  returnUrl(name: String): String {
    return `assets/resources/${name.toLowerCase()}.png`;
  }

  expandedId: number | null = null;
  toggleItem(id: number) {
    this.expandedId = this.expandedId === id ? null : id;
  }

  trainingDto = signal<TrainingStatsDto | null>(null);
  ngOnInit() {
    this.refresh();
  }

  refresh() {
    this.playerState.loadTopDiv();
    this.loadStats();
    this.loadInventory();
    this.loadMaterials();
  }
  loadInventory() {
    this.inventoryService.loadInventory();
  }
  loadMaterials() {
    this.inventoryService.loadMaterials();
  }

  loadStats() {
    this.http.get<TrainingResponseDto>('/api/training').subscribe({
      next: (data) => {
        this.trainingDto.set(data.trainingStatsDto);
      },
    });
  }
}


