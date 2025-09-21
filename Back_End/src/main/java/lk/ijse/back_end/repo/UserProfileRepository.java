package lk.ijse.back_end.repo;

import lk.ijse.back_end.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    UserProfile findByUser_Email(String email);

}
