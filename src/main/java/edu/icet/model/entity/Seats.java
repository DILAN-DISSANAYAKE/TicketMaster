package edu.icet.model.entity;

import edu.icet.model.enums.SeatStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class Seats {
    @Id
    private String seatId;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Events event;

    private String seatNumber;

    @Enumerated(EnumType.STRING)
    private SeatStatus status;

    private String heldByUserId;
    private LocalDateTime holdExpiry;

    @Version
    private Integer version;
}
