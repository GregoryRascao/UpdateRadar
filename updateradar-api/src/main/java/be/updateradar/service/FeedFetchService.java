
package be.updateradar.service;

import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

import org.springframework.stereotype.Service;

import com.rometools.rome.feed.synd.SyndEntry;
import com.rometools.rome.feed.synd.SyndFeed;
import com.rometools.rome.io.SyndFeedInput;
import com.rometools.rome.io.XmlReader;

import be.updateradar.dto.ArticleFeedItem;

@Service
public class FeedFetchService {

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public List<ArticleFeedItem> fetchArticles(String feedUrl) {

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(feedUrl))
                    .timeout(Duration.ofSeconds(20))
                    .header("User-Agent", "UpdateRadar/1.0 (RSS Reader)")
                    .header("Accept", "application/rss+xml, application/xml, text/xml")
                    .GET()
                    .build();

            HttpResponse<InputStream> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofInputStream());

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Unable to fetch RSS feed. HTTP status: " + response.statusCode());
            }

            SyndFeedInput input = new SyndFeedInput();

            try (InputStream stream = response.body()) {
                SyndFeed feed = input.build(new XmlReader(stream));

                return feed.getEntries().stream()
                        .map(this::mapToArticle)
                        .toList();
            }

        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to fetch RSS feed: " + feedUrl,
                    e);
        }
    }

    private ArticleFeedItem mapToArticle(SyndEntry entry) {

        return new ArticleFeedItem(
                entry.getTitle(),
                entry.getLink(),
                entry.getDescription() != null
                        ? entry.getDescription().getValue()
                        : null,
                entry.getPublishedDate() != null
                        ? entry.getPublishedDate().toInstant()
                                .atOffset(java.time.ZoneOffset.UTC)
                        : null);
    }
}
