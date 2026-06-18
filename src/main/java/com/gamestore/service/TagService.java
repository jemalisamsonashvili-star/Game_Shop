package com.gamestore.service;

import com.gamestore.dto.response.TagResponse;
import java.util.List;

public interface TagService {
    List<TagResponse> getAllTags();
    TagResponse createTag(String name);
    void deleteTag(Long id);
}
