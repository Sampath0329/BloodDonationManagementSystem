package lk.ijse.back_end.service;

import lk.ijse.back_end.dto.DonorAppointmentDTO;
import lk.ijse.back_end.dto.UserProfileDTO;

import java.util.List;

public interface DonorAppointmentService {
    DonorAppointmentDTO saveAppointment(DonorAppointmentDTO dto);
    List<DonorAppointmentDTO> getAllAppointments();

    UserProfileDTO getProfile(String email);
}
