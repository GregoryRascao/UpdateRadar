package be.updateradar.service;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import be.updateradar.dto.ArticleFeedItem;
import be.updateradar.entity.Article;
import be.updateradar.entity.FeedSource;
import be.updateradar.repository.ArticleRepository;
import be.updateradar.repository.FeedSourceRepository;

@Service
public class FeedSourceService {
    private final FeedSourceRepository feedSourceRepository;
    private final FeedFetchService feedFetchService;
    private final ArticleRepository articleRepository;

    public FeedSourceService(FeedSourceRepository feedSourceRepository, FeedFetchService feedFetchService,
            ArticleRepository articleRepository) {
        this.feedSourceRepository = feedSourceRepository;
        this.feedFetchService = feedFetchService;
        this.articleRepository = articleRepository;
    }

    @Transactional(readOnly = true)
    public List<FeedSource> getAllSources() {
        return feedSourceRepository.findAll();
    }

    public FeedSource getSourceById(Long id) {
        return feedSourceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feed source not found with id: " + id));
    }

    public FeedSource createSource(FeedSource feedSource) {
        if (feedSourceRepository.existsByUrl(feedSource.getUrl())) {
            throw new RuntimeException("This source is already saved");
        }
        return feedSourceRepository.save(feedSource);
    }

    @Transactional
    public List<Article> fetchAndSaveArticles(Long sourceId) {
        FeedSource source = getSourceById(sourceId);
        List<ArticleFeedItem> feedItems = feedFetchService.fetchArticles(source.getUrl());

        List<Article> newArticles = new ArrayList<>();

        for (ArticleFeedItem item : feedItems) {

            boolean alreadyExists = articleRepository
                    .existsByFeedSourceIdAndUrl(sourceId, item.url());

            if (!alreadyExists) {

                Article article = new Article();
                article.setTitle(item.title());
                article.setUrl(item.url());
                article.setDescription(item.description());
                article.setPublishedAt(item.publishedAt());

                source.addArticle(article);

                newArticles.add(article);
            }
        }

        List<Article> savedArticles = articleRepository.saveAll(newArticles);

        source.setLastFetchedAt(OffsetDateTime.now());

        return savedArticles;

    }
}
