package com.gamestore.service.impl;

import com.gamestore.dto.request.CreateDeveloperRequest;
import com.gamestore.dto.response.DeveloperResponse;
import com.gamestore.dto.response.GameResponse;
import com.gamestore.dto.response.PagedResponse;
import com.gamestore.entity.Developer;
import com.gamestore.exception.DuplicateResourceException;
import com.gamestore.exception.ResourceNotFoundException;
import com.gamestore.mapper.DeveloperMapper;
import com.gamestore.mapper.GameMapper;
import com.gamestore.repository.DeveloperRepository;
import com.gamestore.repository.GameRepository;
import com.gamestore.service.DeveloperService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;
    private final GameRepository gameRepository;
    private final DeveloperMapper developerMapper;
    private final GameMapper gameMapper;

    @Override
    public List<DeveloperResponse> getAllDevelopers() {
        return developerRepository.findAll().stream()
                .map(developerMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DeveloperResponse getDeveloper(Long id) {
        Developer developer = developerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Developer", id));
        return developerMapper.toResponse(developer);
    }

    @Override
    public PagedResponse<GameResponse> getGamesByDeveloper(Long id, Pageable pageable) {
        return PagedResponse.of(gameRepository.findByDeveloperId(id, pageable).map(gameMapper::toResponse));
    }

    @Override
    @Transactional
    public DeveloperResponse createDeveloper(CreateDeveloperRequest request) {
        if (developerRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Developer name already exists");
        }
        Developer developer = Developer.builder()
                .name(request.getName())
                .description(request.getDescription())
                .websiteUrl(request.getWebsiteUrl())
                .logoUrl(request.getLogoUrl())
                .country(request.getCountry())
                .foundedYear(request.getFoundedYear())
                .build();
        return developerMapper.toResponse(developerRepository.save(developer));
    }

    @Override
    @Transactional
    public DeveloperResponse updateDeveloper(Long id, CreateDeveloperRequest request) {
        Developer developer = developerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Developer", id));

        if (!developer.getName().equals(request.getName()) && developerRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Developer name already exists");
        }

        developer.setName(request.getName());
        developer.setDescription(request.getDescription());
        developer.setWebsiteUrl(request.getWebsiteUrl());
        developer.setLogoUrl(request.getLogoUrl());
        developer.setCountry(request.getCountry());
        developer.setFoundedYear(request.getFoundedYear());

        return developerMapper.toResponse(developerRepository.save(developer));
    }

    @Override
    @Transactional
    public void deleteDeveloper(Long id) {
        if (!developerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Developer", id);
        }
        developerRepository.deleteById(id);
    }
}
