package edu.icet.model.dto;

import edu.icet.model.enums.UserTier;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserDTO {
    private String userId;
    private String name;
    private String email;
    private UserTier tier;
}
