package com.gymtracker.service;

import com.gymtracker.exception.NotFoundException;
import com.gymtracker.model.Exercise;
import com.gymtracker.repository.ExerciseRepository;
import com.gymtracker.repository.WorkoutRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;
    private final WorkoutRepository workoutRepository;

    public ExerciseService(ExerciseRepository exerciseRepository, WorkoutRepository workoutRepository) {
        this.exerciseRepository = exerciseRepository;
        this.workoutRepository = workoutRepository;
    }

    public Exercise createExercise(Long workoutId, Exercise exercise) {
        return workoutRepository.findById(workoutId)
                .map(workout -> {
                    exercise.setWorkout(workout);
                    return exerciseRepository.save(exercise);
                })
                .orElseThrow(() -> new NotFoundException("Workout not found with id " + workoutId));
    }

    public List<Exercise> getExercisesByWorkout(Long workoutId) {
        return exerciseRepository.findByWorkoutId(workoutId);
    }

    public Exercise updateExercise(Long exerciseId, Exercise updatedExercise) {
        return exerciseRepository.findById(exerciseId)
                .map(exercise -> {
                    exercise.setName(updatedExercise.getName());
                    exercise.setSets(updatedExercise.getSets());
                    exercise.setReps(updatedExercise.getReps());
                    exercise.setWeight(updatedExercise.getWeight());
                    return exerciseRepository.save(exercise);
                })
                .orElseThrow(() -> new NotFoundException("Exercise not found with id " + exerciseId));
    }

    public void deleteExercise(Long exerciseId) {
        exerciseRepository.deleteById(exerciseId);
    }
}
