package lk.ijse.back_end.service.impl;

import lk.ijse.back_end.dto.DonorAppointmentDTO;
import lk.ijse.back_end.dto.UserProfileDTO;
import lk.ijse.back_end.entity.DonorAppointment;
import lk.ijse.back_end.entity.UserProfile;
import lk.ijse.back_end.repo.DonorAppointmentRepo;
import lk.ijse.back_end.repo.UserProfileRepository;
import lk.ijse.back_end.service.DonorAppointmentService;
import lk.ijse.back_end.service.UserProfileService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DonorAppointmentServiceImpl implements DonorAppointmentService {

    private final DonorAppointmentRepo donorAppointmentRepo;
    private final ModelMapper mapper;
    private final UserProfileRepository userProfileRepo;
    private final UserProfileService userProfileService;

    @Override
    public DonorAppointmentDTO saveAppointment(DonorAppointmentDTO dto) {
        System.out.println("dto " + dto);

        // Map dto → entity
        DonorAppointment appointment = mapper.map(dto, DonorAppointment.class);

        // 🔑 Find the user profile by email
        UserProfile userProfile = userProfileRepo.findByUser_Email(dto.getEmail());
        if (userProfile == null) {
            throw new RuntimeException("UserProfile not found for email: " + dto.getEmail());
        }

        // Link appointment to profile
        appointment.setUserProfile(userProfile);

        // Save entity
        appointment = donorAppointmentRepo.save(appointment);

        return mapper.map(appointment, DonorAppointmentDTO.class);
    }


    @Override
    public List<DonorAppointmentDTO> getAllAppointments() {
        return donorAppointmentRepo.findAll().stream()
                .map(appointment -> mapper.map(appointment, DonorAppointmentDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public UserProfileDTO getProfile(String email) {
        return userProfileService.getProfile(email);
    }
}
