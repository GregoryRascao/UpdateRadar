import { HttpClient } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { Article } from "../models/article.model";

@Injectable({
    providedIn: 'root'
})
export class ArticleService {
    private readonly http = inject(HttpClient)
    private readonly apiUrl = 'http://localhost:8080/api/articles';

    getAllArticles(): Observable<Article[]> {
        return this.http.get<Article[]>(this.apiUrl);
    }
}