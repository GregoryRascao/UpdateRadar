export interface FeedSource {
    id: number;
    name: string;
    url: string;
    category: string;
    enabled: boolean;
    lastFetchedAt: string | null;
}
export interface FeedSourceRequest {
    name: string;
    url: string;
    category: string;
}