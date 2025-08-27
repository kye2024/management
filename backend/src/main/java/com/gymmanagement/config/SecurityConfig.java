package com.gymmanagement.config;

import com.gymmanagement.auth.JwtUtil;
import com.gymmanagement.repository.UserRepository;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;

@Configuration
public class SecurityConfig {
  private final JwtUtil jwt;
  private final UserRepository userRepo;

  public SecurityConfig(JwtUtil jwt, UserRepository userRepo) {
    this.jwt = jwt;
    this.userRepo = userRepo;
  }

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http.csrf(c -> c.disable())
        .cors(Customizer.withDefaults())
        .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(
            a ->
                a.requestMatchers("/auth/**")
                    .permitAll()
                    .requestMatchers(HttpMethod.POST, "/graphql")
                    .permitAll()
                    .anyRequest()
                    .authenticated())
        .addFilterBefore(new JwtFilter(jwt, userRepo), UsernamePasswordAuthenticationFilter.class);
    return http.build();
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  static class JwtFilter extends OncePerRequestFilter {
    private final JwtUtil jwt;
    private final UserRepository userRepo;

    JwtFilter(JwtUtil j, UserRepository r) {
      jwt = j;
      userRepo = r;
    }

    @Override
    protected void doFilterInternal(
        HttpServletRequest req, HttpServletResponse res, FilterChain chain)
        throws ServletException, IOException {
      String h = req.getHeader("Authorization");
      if (h != null && h.startsWith("Bearer ")) {
        String email = jwt.validateAndGetSubject(h.substring(7));
        if (email != null
            && (org.springframework.security.core.context.SecurityContextHolder.getContext()
                    .getAuthentication()
                == null)) {
          var u = userRepo.findByEmail(email).orElse(null);
          if (u != null) {
            UserDetails ud =
                User.withUsername(u.getEmail())
                    .password(u.getPassword())
                    .authorities("ROLE_" + u.getRole())
                    .build();
            var auth = new UsernamePasswordAuthenticationToken(ud, null, ud.getAuthorities());
            org.springframework.security.core.context.SecurityContextHolder.getContext()
                .setAuthentication(auth);
          }
        }
      }
      chain.doFilter(req, res);
    }
  }
}
