package pl.wsb.kms.workout.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kms.workout.entity.WorkoutSession;

class WorkoutExerciseRepository extends JpaRepository<WorkoutSession, Long> {
    @Autowired
    private WorkoutSession workoutSession;


}