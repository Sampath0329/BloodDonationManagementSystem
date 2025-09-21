package lk.ijse.back_end.dto;

import lk.ijse.back_end.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponseDTO {
    private String username;
    private String email;
    private String accessToken;
    private Role role;
}
