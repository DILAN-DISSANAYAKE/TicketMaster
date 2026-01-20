package edu.icet.service;

import edu.icet.model.dto.SeatHoldResponseDTO;

public interface SeatService {
    SeatHoldResponseDTO holdSeat(String seatId, String userId);
}
