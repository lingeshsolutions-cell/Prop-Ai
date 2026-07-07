package com.propai.backend.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class PropertyResponse {

    private Long id;
    private String name;
    private String location;
    private String type;
    private BigDecimal price;
    private Integer area;
    private String status;
    private String description;
}