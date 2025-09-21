package lk.ijse.back_end.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisterDTO {
    private String email;
    private String fullName;
    private String password;
    private String role; // "ADMIN" or "USER"


}
