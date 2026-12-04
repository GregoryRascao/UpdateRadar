package be.updateradar.dto;

import be.updateradar.entity.FeedCategory;

public record FeedSourceRequest(String name, String url, FeedCategory category) {
}
