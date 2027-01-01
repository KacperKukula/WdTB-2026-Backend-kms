package pl.wsb.kms.workout.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.kms.workout.dto.PlanTemplatePopularityDTO;
import pl.wsb.kms.workout.dto.UpdatePerceivedEffortRequestDTO;
import pl.wsb.kms.workout.dto.WorkoutSessionResponseDTO;
import pl.wsb.kms.workout.entity.WorkoutSession;
import pl.wsb.kms.workout.repository.WorkoutSessionRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class WorkoutSessionService {

    private final WorkoutSessionRepository sessions;

    public WorkoutSessionService(WorkoutSessionRepository sessions) {
        this.sessions = sessions;
    }

    public WorkoutSessionResponseDTO byId(Long id) {
        return WorkoutSessionResponseDTO.from(find(id));
    }

    public List<PlanTemplatePopularityDTO> planTemplatePopularity() {
        return sessions.planTemplatePopularity()
                .stream()
                .map(PlanTemplatePopularityDTO::from)
                .toList();
    }

    public List<WorkoutSessionResponseDTO> searchByTraineeName(String traineeName) {
        return sessions.findByTrainee_FullName(traineeName)
                .stream()
                .map(WorkoutSessionResponseDTO::from)
                .toList();
    }

    @Transactional
    public WorkoutSessionResponseDTO updatePerceivedEffort(Long id, UpdatePerceivedEffortRequestDTO request) {
        WorkoutSession session = find(id);
        // managed entity: Hibernate writes the change when the transaction commits
        session.changePerceivedEffort(request.getPerceivedEffort());
        return WorkoutSessionResponseDTO.from(session);
    }

    private WorkoutSession find(Long id) {
        return sessions.findById(id)
                .orElseThrow(() -> new WorkoutSessionNotFoundException(id));
    }
}