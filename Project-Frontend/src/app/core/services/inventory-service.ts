import {inject, Injectable, signal} from '@angular/core';
import {ItemModel} from '../../models/item.model';
import {HttpClient} from '@angular/common/http';
import {MaterialsDto} from '../../models/materials.model';



@Injectable({
  providedIn: 'root'
})

export class InventoryService{
  http = inject(HttpClient);



  items=signal<any[]>([])
  materials = signal<Record<string, number>>({});

  loadInventory() {
    this.http.get<Array<ItemModel>>('/api/inventory/get').subscribe(
      {
        next: (data) => {
          this.items.set(data)
        }
      }
    );
  }

  loadMaterials(){
    this.http.get <MaterialsDto> ('/api/inventory/getMaterialInventory').subscribe(
      {
        next: (data) => {
          this.materials.set(data.inventoryList);
          console.log(data.inventoryList)
        }
      }
    )
  }
}
