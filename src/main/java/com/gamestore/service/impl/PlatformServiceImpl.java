package com.gamestore.service.impl;

import com.gamestore.dto.response.PlatformResponse;
import com.gamestore.entity.Platform;
import com.gamestore.exception.DuplicateResourceException;
import com.gamestore.exception.ResourceNotFoundException;
import com.gamestore.mapper.PlatformMapper;
import com.gamestore.repository.PlatformRepository;
import com.gamestore.service.PlatformService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlatformServiceImpl implements PlatformService {

    private final PlatformRepository platformRepository;
    private final PlatformMapper platformMapper;

    @Override
    public List<PlatformResponse> getAllPlatforms() {
        return platformRepository.findAll().stream()
                .map(platformMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PlatformResponse createPlatform(String name) {
        if (platformRepository.existsByName(name)) {
            throw new DuplicateResourceException("Platform name already exists");
        }
        Platform platform = Platform.builder().name(name).build();
        return platformMapper.toResponse(platformRepository.save(platform));
    }

    @Override
    @Transactional
    public void deletePlatform(Long id) {
        if (!platformRepository.existsById(id)) {
            throw new ResourceNotFoundException("Platform", id);
        }
        platformRepository.deleteById(id);
    }
}
