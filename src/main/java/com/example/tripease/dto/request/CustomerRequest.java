package com.example.tripease.dto.request;

import com.example.tripease.Enum.Gender;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor  //default constructor
@AllArgsConstructor
@Getter
@Setter
public class CustomerRequest {
    private String name;
    private String emailId;
    private int age;
    private Gender gender;

}
