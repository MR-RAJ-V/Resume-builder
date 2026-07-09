package com.project.resumebuilder.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterRequest {

    @Email
    @NotBlank(message = "email is requires")
    private String email;
    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 20,message = "name should be between 3 and 20 letters")
    private String name;
    @NotBlank(message = "password is required")
    @Size(min = 8,message ="password should be atleast 8 chars")
    private String password;
    private String profileImageUrl;

}
