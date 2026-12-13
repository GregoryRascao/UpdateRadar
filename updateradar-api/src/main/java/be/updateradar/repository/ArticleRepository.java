package be.updateradar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import be.updateradar.entity.Article;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    boolean existsByFeedSourceIdAndUrl(Long feedSourceId, String url);

    List<Article> findAllByOrderByPublishedAtDesc();
}
