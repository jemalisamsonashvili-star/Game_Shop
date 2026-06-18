package com.gamestore.service;

import com.gamestore.dto.response.PlatformResponse;
import java.util.List;

public interface PlatformService {
    List<PlatformResponse> getAllPlatforms();
    PlatformResponse createPlatform(String name);
    void deletePlatform(Long id);
}
