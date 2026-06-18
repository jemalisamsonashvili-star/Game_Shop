package com.gamestore.service.impl;

import com.gamestore.dto.response.LibraryItemResponse;
import com.gamestore.mapper.LibraryMapper;
import com.gamestore.repository.LibraryRepository;
import com.gamestore.security.SecurityUtils;
import com.gamestore.service.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LibraryServiceImpl implements LibraryService {

    private final LibraryRepository libraryRepository;
    private final LibraryMapper libraryMapper;
    private final SecurityUtils securityUtils;

    @Override
    public List<LibraryItemResponse> getLibrary() {
        Long userId = securityUtils.getCurrentUserId();
        return libraryRepository.findByUserId(userId).stream()
                .map(libraryMapper::toItemResponse)
                .collect(Collectors.toList());
    }

    @Override
    public boolean hasGame(Long gameId) {
        Long userId = securityUtils.getCurrentUserId();
        return libraryRepository.existsByUserIdAndGameId(userId, gameId);
    }
}
