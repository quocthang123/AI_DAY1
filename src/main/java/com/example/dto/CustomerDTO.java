package com.example.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerDTO {
    private Long customerId;
    private Long userId;
    private String companyName;
    private String address;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private String contactPerson;
    private String contactPhone;
    private String contactEmail;
    private BigDecimal creditLimit;
    private BigDecimal paymentsBalance;
    private String status;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}
