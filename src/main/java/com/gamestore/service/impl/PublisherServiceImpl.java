package com.gamestore.service.impl;

import com.gamestore.dto.request.CreatePublisherRequest;
import com.gamestore.dto.response.GameResponse;
import com.gamestore.dto.response.PagedResponse;
import com.gamestore.dto.response.PublisherResponse;
import com.gamestore.entity.Publisher;
import com.gamestore.exception.DuplicateResourceException;
import com.gamestore.exception.ResourceNotFoundException;
import com.gamestore.mapper.GameMapper;
import com.gamestore.mapper.PublisherMapper;
import com.gamestore.repository.GameRepository;
import com.gamestore.repository.PublisherRepository;
import com.gamestore.service.PublisherService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PublisherServiceImpl implements PublisherService {

    private final PublisherRepository publisherRepository;
    private final GameRepository gameRepository;
    private final PublisherMapper publisherMapper;
    private final GameMapper gameMapper;

    @Override
    public List<PublisherResponse> getAllPublishers() {
        return publisherRepository.findAll().stream()
                .map(publisherMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PublisherResponse getPublisher(Long id) {
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Publisher", id));
        return publisherMapper.toResponse(publisher);
    }

    @Override
    public PagedResponse<GameResponse> getGamesByPublisher(Long id, Pageable pageable) {
        return PagedResponse.of(gameRepository.findByPublisherId(id, pageable).map(gameMapper::toResponse));
    }

    @Override
    @Transactional
    public PublisherResponse createPublisher(CreatePublisherRequest request) {
        if (publisherRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Publisher name already exists");
        }
        Publisher publisher = Publisher.builder()
                .name(request.getName())
                .description(request.getDescription())
                .websiteUrl(request.getWebsiteUrl())
                .logoUrl(request.getLogoUrl())
                .country(request.getCountry())
                .build();
        return publisherMapper.toResponse(publisherRepository.save(publisher));
    }

    @Override
    @Transactional
    public PublisherResponse updatePublisher(Long id, CreatePublisherRequest request) {
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Publisher", id));

        if (!publisher.getName().equals(request.getName()) && publisherRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Publisher name already exists");
        }

        publisher.setName(request.getName());
        publisher.setDescription(request.getDescription());
        publisher.setWebsiteUrl(request.getWebsiteUrl());
        publisher.setLogoUrl(request.getLogoUrl());
        publisher.setCountry(request.getCountry());

        return publisherMapper.toResponse(publisherRepository.save(publisher));
    }

    @Override
    @Transactional
    public void deletePublisher(Long id) {
        if (!publisherRepository.existsById(id)) {
            throw new ResourceNotFoundException("Publisher", id);
        }
        publisherRepository.deleteById(id);
    }
}
