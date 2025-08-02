package com.yugo.common.dto.auth;

import java.util.UUID;


import com.yugo.common.enums.DocumentType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DocumentDto {
    private UUID docId;
    private DocumentType docType;
    private String s3Path;
}