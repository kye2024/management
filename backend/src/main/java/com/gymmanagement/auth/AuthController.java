package com.gymmanagement.auth;

import com.gymmanagement.model.User;
import com.gymmanagement.repository.UserRepository;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {
  private final UserRepository userRepo;
  private final PasswordEncoder encoder;
  private final JwtUtil jwt;

  public AuthController(UserRepository userRepo, PasswordEncoder encoder, JwtUtil jwt) {
    this.userRepo = userRepo;
    this.encoder = encoder;
    this.jwt = jwt;
  }

  @PostMapping("/register")
  public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
    String email = body.get("email"), password = body.get("password");
    if (email == null || password == null)
      return ResponseEntity.badRequest().body(Map.of("error", "Missing fields"));
    if (userRepo.existsByEmail(email))
      return ResponseEntity.badRequest().body(Map.of("error", "Email exists"));
    userRepo.save(new User(email, encoder.encode(password), "MEMBER"));
    return ResponseEntity.ok(Map.of("ok", true));
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
    var u = userRepo.findByEmail(body.get("email")).orElse(null);
    if (u == null || !encoder.matches(body.get("password"), u.getPassword()))
      return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
    return ResponseEntity.ok(Map.of("token", jwt.generateToken(u.getEmail())));
  }
}
