import { Component, OnInit, inject, signal } from '@angular/core';
import { DatePipe } from '@angular/common';

import { ArticleService } from '../../core/services/article.service';
import { Article } from '../../core/models/article.model';

@Component({
  selector: 'app-dashboard',
  imports: [DatePipe],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.scss',
})
export class Dashboard implements OnInit {

  private readonly articleService = inject(ArticleService);

  articles = signal<Article[]>([]);
  isLoading = signal(true);
  errorMessage = signal<string | null>(null);

  ngOnInit(): void {
    this.loadArticles();
  }

  private loadArticles(): void {
    this.articleService.getAllArticles().subscribe({
      next: (articles) => {
        console.log('Articles received:', articles);
        console.log('Number of articles:', articles.length);
        this.articles.set(articles);
        this.isLoading.set(false);
      },
      error: (error) => {
        console.error('Failed to load articles:', error);
        this.errorMessage.set('Unable to load articles.');
        this.isLoading.set(false);
      }
    });
  }
}