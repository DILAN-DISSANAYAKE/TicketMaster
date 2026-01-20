package edu.icet.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class Events {
    @Id
    private String eventId;
    private String name;
    private Double basePrice;
    private Boolean isHighDemand;
    private LocalDateTime eventDate;
}
