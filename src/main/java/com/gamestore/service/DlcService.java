package com.gamestore.service;

import com.gamestore.dto.request.CreateDlcRequest;
import com.gamestore.dto.response.DlcResponse;

import java.util.List;

public interface DlcService {
    List<DlcResponse> getDlcsByGameId(Long gameId);
    DlcResponse getDlc(Long id);
    DlcResponse createDlc(CreateDlcRequest request);
    DlcResponse updateDlc(Long id, CreateDlcRequest request);
    void deleteDlc(Long id);
}
