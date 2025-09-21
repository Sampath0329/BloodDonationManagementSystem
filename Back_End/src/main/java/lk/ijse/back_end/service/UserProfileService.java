package lk.ijse.back_end.service;

import lk.ijse.back_end.dto.APIResponse;
import lk.ijse.back_end.dto.PasswordChangeRequest;
import lk.ijse.back_end.dto.UserProfileDTO;
import org.springframework.stereotype.Service;

public interface UserProfileService {
    UserProfileDTO saveOrUpdateProfile(UserProfileDTO dto);

    UserProfileDTO getProfile(String email);

    void changePassword(PasswordChangeRequest request);
}
