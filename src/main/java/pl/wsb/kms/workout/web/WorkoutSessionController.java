package pl.wsb.kms.workout.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.kms.workout.application.WorkoutSessionService;
import pl.wsb.kms.workout.dto.PlanTemplatePopularityDTO;
import pl.wsb.kms.workout.dto.WorkoutSessionResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/workout-sessions")
public class WorkoutSessionController {

    private final WorkoutSessionService service;

    public WorkoutSessionController(WorkoutSessionService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public WorkoutSessionResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/report")
    public List<PlanTemplatePopularityDTO> planTemplatePopularity() {
        return service.planTemplatePopularity();
    }
}