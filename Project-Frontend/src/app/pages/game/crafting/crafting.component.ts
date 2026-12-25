import { Component, inject } from '@angular/core';
import {FormsModule} from '@angular/forms';
import { InventoryService } from '../../../core/services/inventory-service';
import { NgOptimizedImage } from '@angular/common';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'crafting',
  imports: [FormsModule, NgOptimizedImage],
  templateUrl: 'crafting.component.html',
  styleUrl: 'crafting.component.css',
})
export class CraftingComponent {

  inventoryService = inject(InventoryService);
  http = inject(HttpClient);

  craftLeather(){
    this.http.get('api/crafting/leather',{
      responseType:'text'
    }).subscribe({
      next: (data) => {
        console.log(data);
      }
    })
  }
}
