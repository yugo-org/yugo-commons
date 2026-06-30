package com.yugo.common.dto.auth.verification;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class VerificationReviewDto {
    @NotNull
    private boolean approved;

    private String remarks;
}
