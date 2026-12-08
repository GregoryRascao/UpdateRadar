package be.updateradar.dto;

import java.time.OffsetDateTime;

public record ArticleFeedItem(String title, String url, String description, OffsetDateTime publishedAt) {

}
