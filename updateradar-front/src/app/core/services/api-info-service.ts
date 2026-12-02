import { HttpClient } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";
import { Observable } from "rxjs";

export interface ApiInfo {
    application: string;
    status: string;
    message: string
}

@Injectable({
    providedIn: 'root',
})
export class ApiInfoService {
    private readonly http = inject(HttpClient)

    getInfo(): Observable<ApiInfo> {
        return this.http.get<ApiInfo>("http://localhost:8080/api/info")
    }
}
