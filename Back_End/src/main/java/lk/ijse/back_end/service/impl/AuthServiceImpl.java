package lk.ijse.back_end.service.impl;

import lk.ijse.back_end.dto.AuthDTO;
import lk.ijse.back_end.dto.AuthResponseDTO;
import lk.ijse.back_end.dto.RegisterDTO;
import lk.ijse.back_end.entity.Role;
import lk.ijse.back_end.entity.User;
import lk.ijse.back_end.repo.UserRepository;
import lk.ijse.back_end.service.AuthService;
import lk.ijse.back_end.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthResponseDTO authenticate(AuthDTO authDTO){
        // validate credentials
        User user=userRepository.findByEmail(authDTO.getEmail())
                .orElseThrow(()->new RuntimeException("User not found"));
        System.out.println("Database User "+user);
        // check password
        if (!passwordEncoder.matches(
                authDTO.getPassword(),
                user.getPassword())){
            throw new BadCredentialsException("Invalid credentials");
        }
        // generate token
        String token=jwtUtil.generateToken(authDTO.getEmail());
        return new AuthResponseDTO(
                user.getUsername(),
                user.getEmail(),
                token,
                user.getRole()
        );
    }
    // register user
    @Override
    public String register(RegisterDTO registerDTO){
        if (userRepository.findByEmail(registerDTO.getEmail())
                .isPresent()){
            throw new RuntimeException("Email already exists");
        }
        User user=User.builder()
                .email(registerDTO.getEmail())
                .username(registerDTO.getFullName())
                .password(passwordEncoder.encode(registerDTO.getPassword()))
                .role(Role.valueOf(registerDTO.getRole()))
                .build();
        userRepository.save(user);
        return "User registered successfully";
    }
}
