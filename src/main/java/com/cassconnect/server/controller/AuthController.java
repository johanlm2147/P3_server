package com.cassconnect.server.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.*;
import com.cassconnect.server.entity.User;
import com.cassconnect.server.repository.UserRepository;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")          // ← VIGTIGT: hele adressen, inklusiv /api
public class AuthController {


    //Tjekker email og kodeord
    private final AuthenticationManager authenticationManager;
    //Gemmer den bruger i session og sender en cookie til sessionen
    private final SecurityContextRepository securityContextRepository;
    //bruges til at hente navnet
    private final UserRepository userRepository;

    //constructor
    public AuthController(AuthenticationManager authenticationManager,
                          SecurityContextRepository securityContextRepository, UserRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.securityContextRepository = securityContextRepository;
        this.userRepository = userRepository;
    }

    //modtager info fra client
    public record LoginRequest(String email, String password) {}

    @PostMapping("/login")
    //gør så serveren kan sende 401 eller 200
    public ResponseEntity<?> login(@RequestBody LoginRequest request, HttpServletRequest httpRequest, HttpServletResponse httpResponse) {
        //prøver at finde bruger med mail der er blevet sendt og godkender login
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.email().trim().toLowerCase(),
                            request.password()));

            SecurityContext context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(authentication);
            SecurityContextHolder.setContext(context);
            securityContextRepository.saveContext(context, httpRequest, httpResponse);

            User user = userRepository.findByEmail(authentication.getName()).orElseThrow();
            return ResponseEntity.ok(Map.of(
                    "authenticated", true,
                    "email", user.getEmail(),
                    "name", user.getName()
            ));
        } catch (AuthenticationException e) {
            //ellers send denne besked
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Forkert email eller kodeord"));
        }
    }

    @GetMapping("/me")
    //tjekker om personen er godkendt
    public ResponseEntity<?> me(Authentication authentication) {
        //finder bruger og returnere email og navn samt godkendelse at sessionen
        return userRepository.findByEmail(authentication.getName())
                .<ResponseEntity<?>>map(user -> ResponseEntity.ok(Map.of(
                        "authenticated", true,
                        "email", user.getEmail(),
                        "name", user.getName(),
                        "Id", user.getUserId()
                )))
        // ellers nægter den adgang
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletRequest request) {
        //fjerner cookie session
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        SecurityContextHolder.clearContext();
        return ResponseEntity.noContent().build();
    }
}