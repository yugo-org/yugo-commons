package com.yugo.common.dto.auth.verification;

import com.yugo.common.enums.verification.VerificationRequestStatus;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class VerificationReviewResponse {
    private UUID requestId;
    private VerificationRequestStatus status;
    private String message;
}
