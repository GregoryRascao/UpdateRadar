package be.updateradar.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import be.updateradar.dto.FeedSourceResponse;
import be.updateradar.mapper.FeedSourceMapper;
import be.updateradar.service.FeedSourceService;

@RestController
@RequestMapping("/api/sources")
public class FeedSourceController {
    private final FeedSourceService feedSourceService;
    private final FeedSourceMapper feedSourceMapper;

    public FeedSourceController(FeedSourceService feedSourceService, FeedSourceMapper feedSourceMapper) {
        this.feedSourceService = feedSourceService;
        this.feedSourceMapper = feedSourceMapper;
    }

    @GetMapping()
    public List<FeedSourceResponse> getAllSources() {
        return feedSourceService.getAllSources().stream().map(feedSourceMapper::toDTO).toList();
    }

}
