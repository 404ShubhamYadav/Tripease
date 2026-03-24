package com.example.tripease.dto.responce;

import lombok.*;

@NoArgsConstructor  //default constructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class DriverResponse {
    private int driverId;
    private String name;
    private String emailId;
    private int age;
}
