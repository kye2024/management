package com.gymmanagement.graphql;

import com.gymmanagement.model.User;
import com.gymmanagement.repository.UserRepository;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;

@Controller
public class GraphqlController {
  private final UserRepository userRepo;
  private final List<Map<String, Object>> plans = Collections.synchronizedList(new ArrayList<>());
  private final AtomicLong planId = new AtomicLong(1);

  public GraphqlController(UserRepository userRepo) {
    this.userRepo = userRepo;
    plans.add(
        Map.of(
            "id",
            planId.getAndIncrement(),
            "name",
            "Full Body Beginner",
            "exercises",
            List.of("Squat 3x10", "Pushup 3x12", "Row 3x10")));
  }

  record WorkoutPlan(Long id, String name, List<String> exercises) {}

  @QueryMapping
  public User me(@AuthenticationPrincipal UserDetails principal) {
    if (principal == null) return null;
    return userRepo.findByEmail(principal.getUsername()).orElse(null);
  }

  @QueryMapping
  public List<WorkoutPlan> workoutPlans() {
    List<WorkoutPlan> out = new ArrayList<>();
    synchronized (plans) {
      for (var p : plans) {
        out.add(
            new WorkoutPlan(
                Long.valueOf(p.get("id").toString()),
                p.get("name").toString(),
                (List<String>) p.get("exercises")));
      }
    }
    return out;
  }

  @MutationMapping
  public WorkoutPlan createWorkoutPlan(@Argument String name, @Argument List<String> exercises) {
    var id = planId.getAndIncrement();
    plans.add(Map.of("id", id, "name", name, "exercises", exercises));
    return new WorkoutPlan(id, name, exercises);
  }
}
