package hr.algebra.controller;

import hr.algebra.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String username) {
        // Demo: svatko tko pošalje username dobiva token
        String token = jwtUtil.generateToken(username);
        return ResponseEntity.ok(token);
    }
}
