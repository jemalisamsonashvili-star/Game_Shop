package com.gamestore.service;

import com.gamestore.dto.request.CreateDeveloperRequest;
import com.gamestore.dto.response.DeveloperResponse;
import com.gamestore.dto.response.GameResponse;
import com.gamestore.dto.response.PagedResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface DeveloperService {
    List<DeveloperResponse> getAllDevelopers();
    DeveloperResponse getDeveloper(Long id);
    PagedResponse<GameResponse> getGamesByDeveloper(Long id, Pageable pageable);
    DeveloperResponse createDeveloper(CreateDeveloperRequest request);
    DeveloperResponse updateDeveloper(Long id, CreateDeveloperRequest request);
    void deleteDeveloper(Long id);
}
