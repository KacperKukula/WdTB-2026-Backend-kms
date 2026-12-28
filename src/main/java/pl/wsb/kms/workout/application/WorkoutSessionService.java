package pl.wsb.kms.workout.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.kms.workout.repository.WorkoutSessionRepository;

@Service
@Transactional(readOnly = true)
public class WorkoutSessionService {

    private final WorkoutSessionRepository sessions;

    public WorkoutSessionService(WorkoutSessionRepository sessions) {
        this.sessions = sessions;
    }
}