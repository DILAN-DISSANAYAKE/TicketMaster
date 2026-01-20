package edu.icet.service.imp;

import edu.icet.exception.SeatLockedException;
import edu.icet.model.dto.SeatHoldResponseDTO;
import edu.icet.model.entity.Seats;
import edu.icet.model.enums.SeatStatus;
import edu.icet.repository.SeatsRepository;
import edu.icet.service.SeatService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SeatServiceImp implements SeatService {
    private final SeatsRepository seatsRepository;

    @Override
    @Transactional
    public SeatHoldResponseDTO holdSeat(String seatId, String userId) {
        Seats seat = seatsRepository.findByIdWithLock(seatId)
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        LocalDateTime now = LocalDateTime.now();
        boolean isAvailable = seat.getStatus() == SeatStatus.AVAILABLE;
        boolean isExpired = seat.getHoldExpiry() != null && now.isAfter(seat.getHoldExpiry());

        if (isAvailable || isExpired) {
            seat.setStatus(SeatStatus.HELD);
            seat.setHeldByUserId(userId);
            seat.setHoldExpiry(now.plusMinutes(10));
            seatsRepository.save(seat);

            SeatHoldResponseDTO dto = new SeatHoldResponseDTO();
            dto.setSeatId(seatId);
            dto.setStatus(SeatStatus.HELD);
            dto.setHoldExpiryTimestamp(seat.getHoldExpiry());
            return dto;
        } else {
            long secondsLeft = java.time.Duration.between(now, seat.getHoldExpiry()).getSeconds();
            throw new SeatLockedException("Seat locked" ,secondsLeft);
        }
    }
}
