package pl.wsb.kms.workout.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.kms.workout.entity.WorkoutSession;

@DataJpaTest
class P1WorkoutSessionRepositoryTest {
    @Autowired
    private WorkoutSession workoutSession;


}