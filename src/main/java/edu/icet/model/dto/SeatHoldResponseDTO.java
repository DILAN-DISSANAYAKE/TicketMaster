package edu.icet.model.dto;

import java.time.LocalDateTime;

import edu.icet.model.enums.SeatStatus;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SeatHoldResponseDTO {
    private String seatId;
    private SeatStatus status;
    private LocalDateTime holdExpiryTimestamp;
    private String message;
}