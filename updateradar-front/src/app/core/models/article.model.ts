export interface Article {
    id: number,
    title: string;
    url: string;
    description: string | null;
    publishedAt: string | null;
    read: boolean;
    favorite: boolean;
    category: string;
    sourceName: string;
}