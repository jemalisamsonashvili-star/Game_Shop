package com.gamestore.service.impl;

import com.gamestore.dto.request.CreateDlcRequest;
import com.gamestore.dto.response.DlcResponse;
import com.gamestore.entity.Dlc;
import com.gamestore.entity.Game;
import com.gamestore.exception.ResourceNotFoundException;
import com.gamestore.mapper.DlcMapper;
import com.gamestore.repository.DlcRepository;
import com.gamestore.repository.GameRepository;
import com.gamestore.service.DlcService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DlcServiceImpl implements DlcService {

    private final DlcRepository dlcRepository;
    private final GameRepository gameRepository;
    private final DlcMapper dlcMapper;

    @Override
    public List<DlcResponse> getDlcsByGameId(Long gameId) {
        return dlcRepository.findByBaseGameIdAndIsActiveTrue(gameId).stream()
                .map(dlcMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DlcResponse getDlc(Long id) {
        Dlc dlc = dlcRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DLC", id));
        return dlcMapper.toResponse(dlc);
    }

    @Override
    @Transactional
    public DlcResponse createDlc(CreateDlcRequest request) {
        Game baseGame = gameRepository.findById(request.getBaseGameId())
                .orElseThrow(() -> new ResourceNotFoundException("Game", request.getBaseGameId()));

        Dlc dlc = Dlc.builder()
                .baseGame(baseGame)
                .title(request.getTitle())
                .description(request.getDescription())
                .price(request.getPrice())
                .coverImageUrl(request.getCoverImageUrl())
                .releaseDate(request.getReleaseDate())
                .build();

        return dlcMapper.toResponse(dlcRepository.save(dlc));
    }

    @Override
    @Transactional
    public DlcResponse updateDlc(Long id, CreateDlcRequest request) {
        Dlc dlc = dlcRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DLC", id));

        if (!dlc.getBaseGame().getId().equals(request.getBaseGameId())) {
            Game baseGame = gameRepository.findById(request.getBaseGameId())
                    .orElseThrow(() -> new ResourceNotFoundException("Game", request.getBaseGameId()));
            dlc.setBaseGame(baseGame);
        }

        dlc.setTitle(request.getTitle());
        dlc.setDescription(request.getDescription());
        dlc.setPrice(request.getPrice());
        dlc.setCoverImageUrl(request.getCoverImageUrl());
        dlc.setReleaseDate(request.getReleaseDate());

        return dlcMapper.toResponse(dlcRepository.save(dlc));
    }

    @Override
    @Transactional
    public void deleteDlc(Long id) {
        Dlc dlc = dlcRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DLC", id));
        dlc.setIsActive(false);
        dlcRepository.save(dlc);
    }
}
