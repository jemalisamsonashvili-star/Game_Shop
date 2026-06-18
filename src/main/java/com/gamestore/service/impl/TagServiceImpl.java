package com.gamestore.service.impl;

import com.gamestore.dto.response.TagResponse;
import com.gamestore.entity.Tag;
import com.gamestore.exception.DuplicateResourceException;
import com.gamestore.exception.ResourceNotFoundException;
import com.gamestore.mapper.TagMapper;
import com.gamestore.repository.TagRepository;
import com.gamestore.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {

    private final TagRepository tagRepository;
    private final TagMapper tagMapper;

    @Override
    public List<TagResponse> getAllTags() {
        return tagRepository.findAll().stream()
                .map(tagMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public TagResponse createTag(String name) {
        if (tagRepository.existsByName(name)) {
            throw new DuplicateResourceException("Tag name already exists");
        }
        Tag tag = Tag.builder().name(name).build();
        return tagMapper.toResponse(tagRepository.save(tag));
    }

    @Override
    @Transactional
    public void deleteTag(Long id) {
        if (!tagRepository.existsById(id)) {
            throw new ResourceNotFoundException("Tag", id);
        }
        tagRepository.deleteById(id);
    }
}
