package com.yugo.common.dto.route;

import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FareCalculation {
    private BigDecimal baseFare;
    private BigDecimal finalFare;
    private BigDecimal discountAmount;
    private String currency = "NPR";
}
