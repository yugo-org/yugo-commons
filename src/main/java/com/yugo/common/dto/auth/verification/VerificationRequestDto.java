package com.yugo.common.dto.auth.verification;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yugo.common.dto.auth.DocumentDto;
import com.yugo.common.enums.verification.VerificationRequestStatus;
import com.yugo.common.enums.verification.VerificationRequestType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class VerificationRequestDto {
    private UUID requestId;
    private VerificationRequestStatus status;
    private VerificationRequestType requestType;
    private List<DocumentDto> documents;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    private LocalDateTime createdAt;
}