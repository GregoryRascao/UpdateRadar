
package be.updateradar.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import be.updateradar.dto.ArticleResponse;
import be.updateradar.entity.Article;
import be.updateradar.repository.ArticleRepository;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    @Transactional(readOnly = true)
    public List<ArticleResponse> getAllArticles() {

        return articleRepository.findAllByOrderByPublishedAtDesc()
                .stream()
                .map(this::mapToArticleResponse)
                .toList();
    }

    private ArticleResponse mapToArticleResponse(Article article) {

        return new ArticleResponse(
                article.getId(),
                article.getTitle(),
                article.getUrl(),
                article.getDescription(),
                article.getPublishedAt(),
                article.isRead(),
                article.isFavorite(),
                article.getFeedSource().getCategory().name(),
                article.getFeedSource().getName());
    }
}
