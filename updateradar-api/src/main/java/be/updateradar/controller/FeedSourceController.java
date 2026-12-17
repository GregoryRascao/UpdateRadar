package be.updateradar.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import be.updateradar.dto.ArticleFeedItem;
import be.updateradar.dto.FeedSourceRequest;
import be.updateradar.dto.FeedSourceResponse;
import be.updateradar.entity.FeedSource;
import be.updateradar.mapper.FeedSourceMapper;
import be.updateradar.service.FeedFetchService;
import be.updateradar.service.FeedSourceService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sources")
@CrossOrigin(origins = "http://localhost:4200")
public class FeedSourceController {
    private final FeedSourceService feedSourceService;
    private final FeedSourceMapper feedSourceMapper;

    public FeedSourceController(FeedSourceService feedSourceService, FeedSourceMapper feedSourceMapper,
            FeedFetchService feedFetchService) {
        this.feedSourceService = feedSourceService;
        this.feedSourceMapper = feedSourceMapper;
    }

    @GetMapping()
    public List<FeedSourceResponse> getAllSources() {
        return feedSourceService.getAllSources().stream().map(feedSourceMapper::toDTO).toList();
    }

    @PostMapping("/{id}/fetch")
    public List<ArticleFeedItem> fetchArticles(@PathVariable Long id) {

        return feedSourceService.fetchAndSaveArticles(id)
                .stream()
                .map(article -> new ArticleFeedItem(
                        article.getTitle(),
                        article.getUrl(),
                        article.getDescription(),
                        article.getPublishedAt()))
                .toList();
    }

    @GetMapping("/{id}")
    public FeedSourceResponse getSourceById(@PathVariable Long id) {
        return feedSourceMapper.toDTO(feedSourceService.getSourceById(id));
    }

    @PostMapping
    public FeedSourceResponse createSource(@Valid @RequestBody FeedSourceRequest request) {
        FeedSource feedSource = feedSourceMapper.toEntity(request);

        FeedSource savedSource = feedSourceService.createSource(feedSource);

        return feedSourceMapper.toDTO(savedSource);
    }

}
