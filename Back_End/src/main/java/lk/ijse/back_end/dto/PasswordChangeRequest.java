package lk.ijse.back_end.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PasswordChangeRequest {
    private String email;
    private String currentPassword;
    private String newPassword;
}
