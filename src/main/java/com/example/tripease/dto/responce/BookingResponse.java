package com.example.tripease.dto.responce;

import com.example.tripease.Enum.TripStatus;
import lombok.*;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BookingResponse {
    private String destination;

    private String pickup;

    private double tripDistanceInKm;

    CustomerResponse customer;
    CabResponse cab;

    private TripStatus tripStatus;
    private double billAmount;

    private Date bookAt;

    private Date lastUpdateAt;
}
