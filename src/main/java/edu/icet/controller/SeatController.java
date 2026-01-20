package edu.icet.controller;

import edu.icet.model.dto.SeatHoldRequestDTO;
import edu.icet.model.dto.SeatHoldResponseDTO;
import edu.icet.service.SeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/seats")
@RequiredArgsConstructor
public class SeatController {

    private final SeatService seatService;

    @PostMapping("/{id}/hold")
    public ResponseEntity<SeatHoldResponseDTO> holdSeat(@PathVariable("id") String id, @RequestBody SeatHoldRequestDTO holdRequest) {

        SeatHoldResponseDTO response = seatService.holdSeat(id, holdRequest.getUserId());
        return ResponseEntity.ok(response);
    }
}
