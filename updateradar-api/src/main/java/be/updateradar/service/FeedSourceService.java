package be.updateradar.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import be.updateradar.entity.FeedSource;
import be.updateradar.repository.FeedSourceRepository;

@Service
public class FeedSourceService {
    private final FeedSourceRepository feedSourceRepository;

    public FeedSourceService(FeedSourceRepository feedSourceRepository) {
        this.feedSourceRepository = feedSourceRepository;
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
}
