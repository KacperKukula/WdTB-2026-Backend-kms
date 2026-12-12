package pl.wsb.kms.workout.application;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.kms.plan.entity.TrainingPlanTemplate;
import pl.wsb.kms.plan.repository.TrainingPlanTemplateRepository;
import pl.wsb.kms.trainee.entity.TraineeProfile;
import pl.wsb.kms.trainee.repository.TraineeProfileRepository;
import pl.wsb.kms.workout.entity.WorkoutSession;
import pl.wsb.kms.workout.repository.WorkoutSessionRepository;
import pl.wsb.kms.workout.web.CreateWorkoutSessionRequest;
import pl.wsb.kms.workout.web.WorkoutSessionResponse;

import java.util.List;

@Service
public class WorkoutSessionService {

    private final WorkoutSessionRepository sessions;
    private final TraineeProfileRepository trainees;
    private final TrainingPlanTemplateRepository planTemplates;

    public WorkoutSessionService(WorkoutSessionRepository sessions,
                                 TraineeProfileRepository trainees,
                                 TrainingPlanTemplateRepository planTemplates) {
        this.sessions = sessions;
        this.trainees = trainees;
        this.planTemplates = planTemplates;
    }

    @Transactional(readOnly = true)
    public List<WorkoutSessionResponse> findAll() {
        return sessions.findAll(Sort.by(Sort.Direction.DESC, "performedAt")).stream()
                .map(WorkoutSessionResponse::from)
                .toList();
    }

    @Transactional
    public WorkoutSessionResponse create(CreateWorkoutSessionRequest request) {
        TraineeProfile trainee = trainees.findById(request.getTraineeId())
                .orElseThrow(() -> new TraineeNotFoundException(request.getTraineeId()));

        TrainingPlanTemplate planTemplate = null;
        if (request.getPlanTemplateId() != null) {
            planTemplate = planTemplates.findById(request.getPlanTemplateId())
                    .orElseThrow(() -> new PlanTemplateNotFoundException(request.getPlanTemplateId()));
        }

        WorkoutSession session = new WorkoutSession(trainee, planTemplate, request.getPerformedAt(),
                request.getDurationMinutes(), request.getPerceivedEffort(), request.getNotes());
        return WorkoutSessionResponse.from(sessions.save(session));
    }
}
