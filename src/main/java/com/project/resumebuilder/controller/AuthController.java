package com.project.resumebuilder.controller;

import com.project.resumebuilder.dto.AuthResponse;
import com.project.resumebuilder.dto.RegisterRequest;
import com.project.resumebuilder.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import static com.project.resumebuilder.utill.AppConstants.*;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping(AUTH_CONTROLLER)
public class AuthController {

    private  final AuthService authService;

    @PostMapping(REGISTER)
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request)
    {

        log.info("inside authController - register() : {}",request);
           AuthResponse response=authService.register(request);
           log.info("response from service :{}",response);
           return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping(VERIFY_EMAIL)
    public ResponseEntity<?>  verifyEmail(@RequestParam String token)
    {
        log.info("inside authController - verifyEmaill() : {}",token);
        authService.verifyEmail(token);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("message" , "Email Verified Successfully"));
    }
}
