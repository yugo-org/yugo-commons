package com.yugo.common.dto.trip;

import com.yugo.common.dto.auth.UserResponse;
import com.yugo.common.enums.TripStatus;
import com.yugo.common.enums.UserType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TripUserResponse {
    private String tripId;
    private UserResponse user;
    private String fare;
    private TripStatus status;
    private Instant startTime;
    private Instant endTime;
    private String startStopName;
    private String endStopName;
}