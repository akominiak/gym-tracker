package com.gymtracker.controller;

import com.gymtracker.model.Workout;
import com.gymtracker.service.WorkoutService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/workouts")
public class WorkoutController {


    private final WorkoutService workoutService;

    public WorkoutController(WorkoutService workoutService) {
        this.workoutService = workoutService;
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<Workout> createWorkout(
            @PathVariable Long userId,
            @RequestBody Workout workout
    ) {
        return ResponseEntity.ok(workoutService.createWorkout(userId, workout));
    }

    @GetMapping
    public ResponseEntity<List<Workout>> getAllWorkouts() {
        return ResponseEntity.ok(workoutService.getAllWorkouts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Workout> getWorkout(@PathVariable Long id) {
        Workout workout = workoutService.getWorkout(id);
        return workout != null ? ResponseEntity.ok(workout) : ResponseEntity.notFound().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Workout>> getWorkoutsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(workoutService.getWorkoutsByUser(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Workout> updateWorkout(@PathVariable Long id, @RequestBody Workout workout) {
        Workout updated = workoutService.updateWorkout(id, workout);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkout(@PathVariable Long id) {
        workoutService.deleteWorkout(id);
        return ResponseEntity.noContent().build();
    }

}
