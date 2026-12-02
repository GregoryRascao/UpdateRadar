package be.updateradar.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "articles", uniqueConstraints = @UniqueConstraint(name = "uk_article_source_url", columnNames = {
        "feed_source_id", "url" }))
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String title;

    @Column(nullable = false, length = 2048)
    private String url;

    @Column(columnDefinition = "text")
    private String description;

    @Column(name = "published_at")
    private OffsetDateTime publishedAt;

    @Column(name = "is_read", nullable = false)
    private boolean read;

    @Column(nullable = false)
    private boolean favorite;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "feed_source_id", nullable = false, foreignKey = @ForeignKey(name = "fk_article_feed_source"))
    private FeedSource feedSource;

    protected Article() {
        // Constructeur requis par JPA.
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public OffsetDateTime getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt(OffsetDateTime publishedAt) {
        this.publishedAt = publishedAt;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    public FeedSource getFeedSource() {
        return feedSource;
    }

    public void setFeedSource(FeedSource feedSource) {
        this.feedSource = feedSource;
    }
}