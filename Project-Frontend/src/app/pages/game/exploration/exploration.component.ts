import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterOutlet } from '@angular/router';
import { NgOptimizedImage } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { ExplorationDto } from '../../../models/exploration.model';

@Component({
  selector: 'exploration',
  imports: [FormsModule, RouterOutlet,NgOptimizedImage],
  templateUrl: 'exploration.component.html',
  styleUrl: 'exploration.component.css',
})
export class ExplorationComponent {
  private http= inject(HttpClient)

  lootNames = signal<String[]>([]);
  returnUrl(name:String): String{
    switch(name){
      case 'Rock':
        return 'assets/resources/rock.png';
      case 'String':
        return 'assets/resources/string.png';
      case 'Leather':
        return 'assets/resources/leather.png';
      case 'Stick':
        return 'assets/resources/stick.png';
    }
    return name;
}
  exploreRuins(): void {
    this.http.get<ExplorationDto>('api/exploration/ruins').subscribe(
      {
        next: (dto: ExplorationDto) => {
          this.lootNames.set(dto.loot);
        }
      }

    )
  }
}
