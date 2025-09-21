package lk.ijse.back_end.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "user_profile")
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String bloodGroup;
    private String nicId;
    private String drivingLicenseId;
    private String contact;
    private String age;
    private String address;
    private String gender;

    // One-to-One relationship with User
    @OneToOne
    @JoinColumn(name = "email", referencedColumnName = "email")
    private User user;

    // ✅ One-to-Many with DonorAppointment
    @OneToMany(mappedBy = "userProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DonorAppointment> appointments = new ArrayList<>();

//    public UserProfile(Long id, String bloodGroup, String nicId, String drivingLicenseId, String contact, String age, String address, String gender, User user) {
//        this.id = id;
//        this.bloodGroup = bloodGroup;
//        this.nicId = nicId;
//        this.drivingLicenseId = drivingLicenseId;
//        this.contact = contact;
//        this.age = age;
//        this.address = address;
//        this.gender = gender;
//        this.user = user;
//    }

    @Override
    public String toString() {
        return "UserProfile{" +
                "id=" + id +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", nicId='" + nicId + '\'' +
                ", drivingLicenseId='" + drivingLicenseId + '\'' +
                ", contact='" + contact + '\'' +
                ", age='" + age + '\'' +
                ", address='" + address + '\'' +
                ", gender='" + gender + '\'' +
                ", user=" + user +
                '}';
    }
}
