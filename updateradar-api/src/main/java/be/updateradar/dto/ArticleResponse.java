package be.updateradar.dto;

import java.time.OffsetDateTime;

public record ArticleResponse(Long id, String title, String url, String description, OffsetDateTime publishedAt,
        boolean read, boolean favorite,
        String category, String sourceName) {

}
