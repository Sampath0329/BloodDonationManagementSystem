package lk.ijse.back_end.service;

import lk.ijse.back_end.dto.DonorAppointmentDTO;
import java.util.List;

public interface DonorAppointmentService {
    DonorAppointmentDTO saveAppointment(DonorAppointmentDTO dto);
    List<DonorAppointmentDTO> getAllAppointments();
}
