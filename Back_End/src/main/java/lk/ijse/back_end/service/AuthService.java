package lk.ijse.back_end.service;

import lk.ijse.back_end.dto.AuthDTO;
import lk.ijse.back_end.dto.RegisterDTO;

public interface AuthService {
    String register(RegisterDTO registerDTO);

    Object authenticate(AuthDTO authDTO);
}
