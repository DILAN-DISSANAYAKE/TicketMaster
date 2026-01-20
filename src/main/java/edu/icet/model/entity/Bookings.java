package edu.icet.model.entity;

import edu.icet.model.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class Bookings {
    @Id
    private String bookingId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users user;

    @OneToOne
    @JoinColumn(name = "seat_id")
    private Seats seat;

    private Double amountPaid;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;
}
