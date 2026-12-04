package be.updateradar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import be.updateradar.entity.FeedSource;

public interface FeedSourceRepository extends JpaRepository<FeedSource, Long> {
    boolean existsByUrl(String url);
}
