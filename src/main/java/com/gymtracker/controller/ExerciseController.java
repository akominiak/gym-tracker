package com.gymtracker.controller;

import com.gymtracker.model.Exercise;
import com.gymtracker.model.Workout;
import com.gymtracker.repository.ExerciseRepository;
import com.gymtracker.repository.WorkoutRepository;
import com.gymtracker.service.ExerciseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exercises")
public class ExerciseController {

    private final ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    @PostMapping("/workout/{workoutId}")
    public ResponseEntity<Exercise> createExercise(
            @PathVariable Long workoutId,
            @RequestBody Exercise exercise
    ) {
        return ResponseEntity.ok(exerciseService.createExercise(workoutId, exercise));
    }

    @GetMapping("/workout/{workoutId}")
    public ResponseEntity<List<Exercise>> getExercisesByWorkout(@PathVariable Long workoutId) {
        return ResponseEntity.ok(exerciseService.getExercisesByWorkout(workoutId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Exercise> updateExercise(
            @PathVariable Long id,
            @RequestBody Exercise exercise
    ) {
        return ResponseEntity.ok(exerciseService.updateExercise(id, exercise));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExercise(@PathVariable Long id) {
        exerciseService.deleteExercise(id);
        return ResponseEntity.noContent().build();
    }
}