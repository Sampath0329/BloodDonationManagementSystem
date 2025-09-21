package lk.ijse.back_end.service.impl;


import lk.ijse.back_end.dto.PasswordChangeRequest;
import lk.ijse.back_end.dto.UserProfileDTO;
import lk.ijse.back_end.entity.User;
import lk.ijse.back_end.entity.UserProfile;
import lk.ijse.back_end.repo.UserProfileRepository;
import lk.ijse.back_end.repo.UserRepository;
import lk.ijse.back_end.service.UserProfileService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {

    private final UserProfileRepository userProfileRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;

    @Override
    public UserProfileDTO saveOrUpdateProfile(UserProfileDTO dto) {

        // Fetch the user by email
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check if profile exists
        UserProfile profile = userProfileRepository.findByUser_Email(dto.getEmail());
        if (profile == null) {
            profile = new UserProfile();
            profile.setUser(user); // set user manually
        }

        // Configure ModelMapper to skip id and user
        modelMapper.typeMap(UserProfileDTO.class, UserProfile.class)
                .addMappings(mapper -> {
                    mapper.skip(UserProfile::setId);
                    mapper.skip(UserProfile::setUser);
                });

        // Map DTO fields onto existing entity
        modelMapper.map(dto, profile);

        // Save entity
        UserProfile savedProfile = userProfileRepository.save(profile);

        // Map back to DTO (set email manually)
        UserProfileDTO responseDto = modelMapper.map(savedProfile, UserProfileDTO.class);
        responseDto.setEmail(user.getEmail());

        return responseDto;
    }

    @Override
    public UserProfileDTO getProfile(String email) {
        UserProfile profile = userProfileRepository.findByUser_Email(email);
        if (profile != null) {
            UserProfileDTO dto = modelMapper.map(profile, UserProfileDTO.class);
            dto.setEmail(email); // set email manually
            System.out.println("Retrieved Profile: " + dto.toString());
            return dto;
        }
        return null;
    }

    @Override
    public void changePassword(PasswordChangeRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new RuntimeException("Current password is incorrect");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }
}
