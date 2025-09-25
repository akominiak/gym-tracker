package com.gymtracker.service;

import com.gymtracker.model.Workout;
import com.gymtracker.repository.UserRepository;
import com.gymtracker.repository.WorkoutRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WorkoutService {

    private final WorkoutRepository workoutRepository;
    private final UserRepository userRepository;

    public WorkoutService(WorkoutRepository workoutRepository, UserRepository userRepository) {
        this.workoutRepository = workoutRepository;
        this.userRepository = userRepository;
    }

    public Workout createWorkout(Long userId, Workout workout) {
        return userRepository.findById(userId)
                .map(user -> {
                    workout.setUser(user);
                    return workoutRepository.save(workout);
                })
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<Workout> getWorkoutsByUser(Long userId) {
        return workoutRepository.findByUserId(userId);
    }

    public List<Workout> getAllWorkouts() {
        return workoutRepository.findAll();
    }


    public Workout getWorkout(Long id) {
        return workoutRepository.findById(id).orElse(null);
    }

    public Workout updateWorkout(Long id, Workout updatedWorkout) {
        return workoutRepository.findById(id)
                .map(workout -> {
                    workout.setType(updatedWorkout.getType());
                    workout.setDuration(updatedWorkout.getDuration());
                    workout.setDistance(updatedWorkout.getDistance());
                    return workoutRepository.save(workout);
                })
                .orElse(null);
    }

    public void deleteWorkout(Long id) {
        workoutRepository.deleteById(id);
    }
}
