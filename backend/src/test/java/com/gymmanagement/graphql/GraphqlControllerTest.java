package com.gymmanagement.graphql;

import static org.junit.jupiter.api.Assertions.*;

import com.gymmanagement.repository.UserRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class GraphqlControllerTest {
  @Test
  void workoutPlansSeeded() {
    var repo = Mockito.mock(UserRepository.class);
    var g = new GraphqlController(repo);
    assertFalse(g.workoutPlans().isEmpty());
  }

  @Test
  void meReturnsUser() {
    var repo = Mockito.mock(UserRepository.class);
    Mockito.when(repo.findByEmail("me@example.com"))
        .thenReturn(Optional.of(new com.gymmanagement.model.User("me@example.com", "x", "MEMBER")));
    var g = new GraphqlController(repo);
    var principal =
        org.springframework.security.core.userdetails.User.withUsername("me@example.com")
            .password("x")
            .roles("MEMBER")
            .build();
    assertNotNull(g.me(principal));
  }
}
