package com.example.tripease.transformers;

import com.example.tripease.dto.request.DriverRequest;
import com.example.tripease.dto.responce.DriverResponse;
import com.example.tripease.model.Driver;

public class DriverTransformer {

    public static Driver driverRequestToDriver(DriverRequest driverRequest){
        return Driver.builder()
                .name(driverRequest.getName())
                .emailId(driverRequest.getEmailId())
                .age(driverRequest.getAge())
                .build();
    }

    public static DriverResponse driverToDriverResponse(Driver driver){
        return DriverResponse.builder()
                .driverId(driver.getDriverId())
                .name(driver.getName())
                .emailId(driver.getEmailId())
                .age(driver.getAge())
                .build();
    }
}
