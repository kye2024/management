package com.gymmanagement.auth;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class JwtUtilTest {
  @Test
  void tokenRoundTrip() {
    String secret = "abcdefghijklmnopqrstuvwxyz012345abcdefghijklmnopqrstuvwxyz012345";
    JwtUtil util = new JwtUtil(secret, 10000);
    String tok = util.generateToken("user@example.com");
    assertEquals("user@example.com", util.validateAndGetSubject(tok));
  }
}
