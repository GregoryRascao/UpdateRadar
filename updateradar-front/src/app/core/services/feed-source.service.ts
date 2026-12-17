import { HttpClient } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { FeedSource, FeedSourceRequest } from "../models/feed-source.model";
import { Article } from "../models/article.model";

@Injectable({
    providedIn: 'root'
})
export class FeedSourceService {
    private readonly http = inject(HttpClient);
    private readonly apiUrl = "http://localhost:8080/api/sources";

    getAllSources(): Observable<FeedSource[]> {
        return this.http.get<FeedSource[]>(this.apiUrl);
    }

    createSource(source: FeedSourceRequest): Observable<FeedSource> {
        return this.http.post<FeedSource>(this.apiUrl, source);
    }

    fetchArticles(sourceId: number): Observable<Article[]> {
        return this.http.post<Article[]>(
            `${this.apiUrl}/${sourceId}/fetch`,
            {}
        );
    }
}