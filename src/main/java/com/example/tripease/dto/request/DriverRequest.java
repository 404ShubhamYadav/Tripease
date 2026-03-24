package com.example.tripease.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor  //default constructor
@AllArgsConstructor
@Getter
@Setter
public class DriverRequest {
    private String name;
    private String emailId;
    private int age;
}
