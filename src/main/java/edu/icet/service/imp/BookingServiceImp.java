package edu.icet.service.imp;

import edu.icet.annotation.AuditFailure;
import edu.icet.model.dto.BookingRequestDTO;
import edu.icet.model.dto.BookingResponseDTO;
import edu.icet.model.entity.Bookings;
import edu.icet.model.entity.Seats;
import edu.icet.model.entity.Users;
import edu.icet.model.enums.BookingStatus;
import edu.icet.model.enums.SeatStatus;
import edu.icet.model.enums.UserTier;
import edu.icet.repository.BookingsRepository;
import edu.icet.repository.SeatsRepository;
import edu.icet.repository.UsersRepository;
import edu.icet.service.BookingService;
import edu.icet.service.strategy.PriceStrategy;
import edu.icet.service.strategy.RegularPriceStrategy;
import edu.icet.service.strategy.VipPriceStrategy;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingServiceImp implements BookingService {
    private final BookingsRepository bookingsRepository;
    private final SeatsRepository seatsRepository;
    private final UsersRepository usersRepository;

    @Override
    @Transactional
    @AuditFailure // Spring AOP Audit Shadow [cite: 38, 42, 44]
    public BookingResponseDTO confirmBooking(BookingRequestDTO request) {
        Seats seat = seatsRepository.findByIdWithLock(request.getSeatId())
                .orElseThrow(() -> new RuntimeException("Seat not found"));
        Users user = usersRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));


        PriceStrategy strategy = switch (user.getTier()) {
            case VIP -> new VipPriceStrategy();
            case PLATINUM, REGULAR -> new RegularPriceStrategy();
        };

        Double price = strategy.calculatePrice(seat.getEvent().getBasePrice(), seat.getEvent().getIsHighDemand());

        Bookings booking = new Bookings();
        booking.setBookingId("BK-" + UUID.randomUUID().toString().substring(0,8));
        booking.setUser(user);
        booking.setSeat(seat);
        booking.setAmountPaid(price);
        booking.setStatus(BookingStatus.CONFIRMED);
        bookingsRepository.save(booking);

        seat.setStatus(SeatStatus.SOLD);
        seatsRepository.save(seat);

        BookingResponseDTO response = new BookingResponseDTO();
        response.setBookingId(booking.getBookingId());
        response.setAmountPaid(price);
        response.setStatus(BookingStatus.CONFIRMED);
        response.setPriorityAccess(user.getTier() == UserTier.PLATINUM);
        return response;
    }
}
