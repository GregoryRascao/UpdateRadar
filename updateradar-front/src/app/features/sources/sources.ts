
import { Component, OnInit, inject, signal } from '@angular/core';


import { FeedSource } from '../../core/models/feed-source.model';
import { FeedSourceService } from '../../core/services/feed-source.service';
import { FormBuilder, Validators } from '@angular/forms';
import { ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'app-sources',
  imports: [ReactiveFormsModule],
  templateUrl: './sources.html',
  styleUrl: './sources.scss',
})
export class Sources implements OnInit {

  private readonly feedSourceService = inject(FeedSourceService);
  private readonly formbuilder = inject(FormBuilder);

  fetchingSourceId = signal<number | null>(null);
  fetchMessage = signal<string | null>(null);


  sources = signal<FeedSource[]>([]);
  isLoading = signal(true);
  errorMessage = signal<string | null>(null);
  isSubmitting = signal(false);
  successMessage = signal<string | null>(null);

  categories = [
    'BACKEND',
    'FRONTEND',
    'DEVOPS',
    'CLOUD',
    'LINUX',
    'DATABASE',
    'SECURITY'
  ];

  sourceForm = this.formbuilder.group({
    name: ['', Validators.required, Validators.maxLength(150)],
    url: ['', [Validators.required, Validators.pattern(/^https?:\/\/.+/)]],
    category: ['BACKEND', Validators.required]
  })
  ngOnInit(): void {
    this.loadSources();
  }

  private loadSources(): void {
    this.feedSourceService.getAllSources().subscribe({
      next: (sources) => {
        this.sources.set(sources);
        this.isLoading.set(false);
      },
      error: (error) => {
        console.error('Failed to load sources:', error);
        this.errorMessage.set('Unable to load sources.');
        this.isLoading.set(false);
      }
    });
  }

  private addSource(): void {
    if (this.sourceForm.invalid || this.isSubmitting()) {
      this.sourceForm.markAllAsTouched();
      return;
    }

    this.isSubmitting.set(true);
    this.errorMessage.set(null);
    this.successMessage.set(null);

    const newSource = {
      name: this.sourceForm.value.name!,
      url: this.sourceForm.value.url!,
      category: this.sourceForm.value.category!
    };

    this.feedSourceService.createSource(newSource).subscribe({
      next: (source) => {
        this.sources.update(sources => [...sources, source]);
        this.sourceForm.reset({
          name: '',
          url: '',
          category: 'BACKEND'
        });
        this.successMessage.set('Source added successfully.');
        this.isSubmitting.set(false);
      },
      error: (error) => {
        console.error('Failed to add source:', error);
        this.errorMessage.set(
          error.status === 409
            ? 'This source already exists.'
            : 'Unable to add source.'
        );
        this.isSubmitting.set(false);
      }
    });
  }

  fetchArticles(sourceId: number): void {
    if (this.fetchingSourceId() !== null) {
      return;
    }

    this.fetchingSourceId.set(sourceId);
    this.fetchMessage.set(null);

    this.feedSourceService.fetchArticles(sourceId).subscribe({
      next: (articles) => {
        this.fetchMessage.set(
          `${articles.length} new article(s) retrieved.`
        );
        this.fetchingSourceId.set(null);
      },
      error: (error) => {
        console.error('Failed to fetch articles:', error);
        this.fetchMessage.set('Unable to fetch articles.');
        this.fetchingSourceId.set(null);
      }
    });
  }
}
