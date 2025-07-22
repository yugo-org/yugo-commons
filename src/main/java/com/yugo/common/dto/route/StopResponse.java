package com.yugo.common.dto.route;


import lombok.Data;

import java.util.UUID;

@Data
public class StopResponse {
    private UUID stopId;
    private String code;
    private String name;
    private String landmark;
}
