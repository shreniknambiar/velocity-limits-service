package com.venn.velocitylimits.service;

import com.venn.velocitylimits.dto.LoadRequestDTO;
import com.venn.velocitylimits.dto.LoadResponseDTO;

public interface LimitService {
    LoadResponseDTO processLoad(LoadRequestDTO request);
}
