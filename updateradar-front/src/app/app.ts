import { Component, inject, OnInit } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { ApiInfo, ApiInfoService } from './core/services/api-info-service';

@Component({
  imports: [RouterOutlet],
  selector: 'app-root',
  styleUrl: './app.scss',
  templateUrl: './app.html',
})
export class App implements OnInit {
  protected apiInfo: ApiInfo | null = null;
  protected errorMessage: string | null = null;

  private readonly apiInfoService = inject(ApiInfoService);

  ngOnInit(): void {
    this.apiInfoService.getInfo().subscribe({
      next: (info) => {
        this.apiInfo = info;
      },
      error: () => {
        this.errorMessage = "Unable to retrieve API information.";
      },
    })
  }
}
