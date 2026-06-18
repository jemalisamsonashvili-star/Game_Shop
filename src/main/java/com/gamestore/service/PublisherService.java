package com.gamestore.service;

import com.gamestore.dto.request.CreatePublisherRequest;
import com.gamestore.dto.response.GameResponse;
import com.gamestore.dto.response.PagedResponse;
import com.gamestore.dto.response.PublisherResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PublisherService {
    List<PublisherResponse> getAllPublishers();
    PublisherResponse getPublisher(Long id);
    PagedResponse<GameResponse> getGamesByPublisher(Long id, Pageable pageable);
    PublisherResponse createPublisher(CreatePublisherRequest request);
    PublisherResponse updatePublisher(Long id, CreatePublisherRequest request);
    void deletePublisher(Long id);
}
