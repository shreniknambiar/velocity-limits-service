package com.venn.velocitylimits.service;

import com.venn.velocitylimits.dto.LoadRequestDTO;
import com.venn.velocitylimits.dto.LoadResponseDTO;

public class LimitServiceImpl implements LimitService {

    @Override
    public LoadResponseDTO processLoad(LoadRequestDTO loadRequestDTO) {
        //TODO: load_amount > 5000 return accepted = false
        //TODO: duplicate id, ignore the load request and continue processing
        //TODO: for customer id if amount for the day exceeds 5000, return false
        //TODO: check for no of transaction for the day, if > 3 return false
        //TODO: check for amount for the past 7 days, if > 20000 return false
        return new LoadResponseDTO(
                "22", "2122", false
        );
    }
}
