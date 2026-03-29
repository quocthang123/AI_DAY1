package com.example.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private Long userId;
    private String username;
    private String email;
    private String fullName;
    private String phoneNumber;
    private String status;
    private String keycloakId;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}
