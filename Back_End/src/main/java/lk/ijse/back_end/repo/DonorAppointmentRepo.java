package lk.ijse.back_end.repo;

import lk.ijse.back_end.entity.DonorAppointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonorAppointmentRepo extends JpaRepository<DonorAppointment, Long> {
}
