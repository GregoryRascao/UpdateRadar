package be.updateradar.mapper;

import org.mapstruct.Mapper;

import be.updateradar.dto.FeedSourceRequest;
import be.updateradar.dto.FeedSourceResponse;
import be.updateradar.entity.FeedSource;

@Mapper(componentModel = "spring")
public interface FeedSourceMapper {
    FeedSourceResponse toDTO(FeedSource feedSource);

    FeedSource toEntity(FeedSourceRequest request);

}