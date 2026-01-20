package edu.icet.model.entity;

import edu.icet.model.enums.UserTier;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class Users {
    @Id
    private String userId;
    private String name;
    private String email;

    @Enumerated(EnumType.STRING)
    private UserTier tier;
}
