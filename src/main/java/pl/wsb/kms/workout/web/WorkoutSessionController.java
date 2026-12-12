package pl.wsb.kms.workout.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.kms.workout.application.WorkoutSessionService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/workout-sessions")
public class WorkoutSessionController {

    private final WorkoutSessionService service;

    public WorkoutSessionController(WorkoutSessionService service) {
        this.service = service;
    }

    @GetMapping
    public List<WorkoutSessionResponse> all() {
        return service.findAll();
    }

    @PostMapping
    public ResponseEntity<WorkoutSessionResponse> create(@Valid @RequestBody CreateWorkoutSessionRequest request) {
        WorkoutSessionResponse created = service.create(request);
        return ResponseEntity.created(URI.create("/api/workout-sessions/" + created.getId())).body(created);
    }
}
