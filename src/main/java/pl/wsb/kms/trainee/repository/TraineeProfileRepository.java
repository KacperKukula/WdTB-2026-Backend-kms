package pl.wsb.kms.trainee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kms.trainee.entity.TraineeProfile;

import java.util.List;

public interface TraineeProfileRepository extends JpaRepository<TraineeProfile, Long> {

    // List<TraineeProfile> findById();
}
