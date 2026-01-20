package edu.icet.model.dto;

import edu.icet.model.enums.BookingStatus;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BookingResponseDTO {
    private String bookingId;
    private String seatNumber;
    private Double amountPaid;
    private Boolean priorityAccess;
    private BookingStatus status;
}
