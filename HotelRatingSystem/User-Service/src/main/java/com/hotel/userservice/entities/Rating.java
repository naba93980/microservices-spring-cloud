package com.hotel.userservice.entities;

import jakarta.persistence.Transient;
import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Rating implements Serializable {

    private String ratingId;
    private Long userId;
    private Long hotelId;
    private int rating;
    private String feedback;
    @Transient
    private Hotel hotel;
}
