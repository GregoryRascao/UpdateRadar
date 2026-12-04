package be.updateradar.dto;

import java.time.OffsetDateTime;

import be.updateradar.entity.FeedCategory;

public record FeedSourceResponse(Long id, String name, String url, FeedCategory category, boolean enabled,
                OffsetDateTime lastFetchedAt) {

}
