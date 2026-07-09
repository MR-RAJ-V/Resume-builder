package com.project.resumebuilder.service;

import com.project.resumebuilder.document.User;
import com.project.resumebuilder.dto.AuthResponse;
import com.project.resumebuilder.dto.RegisterRequest;
import com.project.resumebuilder.exception.ResouceExistsException;
import com.project.resumebuilder.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final EmailService emailService;

    @Value("${app.base.url:http://localhost:8080}")
    private String appBaseUrl;

    public AuthResponse register(RegisterRequest request)
    {
        log.info("Inside AuthService : register() {}",request);

        if(userRepository.existsByEmail(request.getEmail()))
        {
            throw new ResouceExistsException("User already Exists");
        }

        User newUser=toDocument(request);
        userRepository.save(newUser);

        sendVerificationEmail(newUser);

        return toResponse(newUser);

    }

    private void sendVerificationEmail(User newUser) {
        log.info("inside authservice : sendVerificationEmail() : {}",newUser);
        try{
            String link=appBaseUrl+"/api/auth/verify-email?token="+newUser.getVerificationToken();

            String html = "<div style='font-family:sans-serif;padding:20px;'>" +
                    "<h2 style='color:#4F46E5;'>Verify your email</h2>" +

                    "<p>Hi <b>" + newUser.getName() + "</b>,</p>" +

                    "<p>Please confirm your email to activate your Resume Builder account.</p>" +

                    "<p>" +
                    "<a href='" + link + "' " +
                    "style='display:inline-block;padding:10px 18px;" +
                    "background:#6366F1;color:white;text-decoration:none;" +
                    "border-radius:6px;font-weight:bold;'>" +
                    "Verify Email" +
                    "</a>" +
                    "</p>" +

                    "<p>Or copy this link:</p>" +
                    "<p style='color:#2563EB;word-break:break-all;'>" + link + "</p>" +

                    "<p>This link expires in <b>24 hours</b>.</p>" +

                    "<p style='color:gray;font-size:13px;'>" +
                    "If you didn't create an account, you can safely ignore this email." +
                    "</p>" +
                    "</div>";
            emailService.sendHtmlEmail(newUser.getEmail(), "verify your email", html);
        } catch (Exception e) {
            log.error("exception occured at VerificationEmail(): {}",e.getMessage());
            throw new RuntimeException("failed to sent email "+e.getMessage());
        }

    }

    private AuthResponse toResponse(User newUser)
    {
        return AuthResponse.builder()
                .id(newUser.getId())
                .name(newUser.getName())
                .email(newUser.getEmail())
                .profileImageUrl(newUser.getProfileImageUrl())
                .subscriptionPlan(newUser.getSubscriptionPlan())
                .emailVerifired(newUser.isEmailVerified())
                .createdAt(newUser.getCreatedAt())
                .updatedAt(newUser.getUpdatedAt())
                .build();
    }

    private User toDocument(RegisterRequest request)
    {
        return User.builder()
            .name(request.getName())
            .email(request.getEmail())
            .password(request.getPassword())
            .profileImageUrl(request.getProfileImageUrl())
            .subscriptionPlan("Basic")
            .emailVerified(false)
            .verificationToken(UUID.randomUUID().toString())
            .verificationEprires(LocalDateTime.now().plusHours(24))
            .build();
    }

    public void verifyEmail(String token)
    {
        log.info("inside verifyEmail(): {}",token);
        User user = userRepository.findByVerificationToken(token)
                .orElseThrow(()->new RuntimeException("invalid or expried token"));

        if(user.getVerificationEprires() != null && user.getVerificationEprires().isBefore(LocalDateTime.now()))
        {
            throw new RuntimeException("verification token is expired ,plz request new one");

        }

        user.setEmailVerified(true);
        user.setVerificationToken(null);
        user.setVerificationEprires(null);

        userRepository.save(user);
    }

}
