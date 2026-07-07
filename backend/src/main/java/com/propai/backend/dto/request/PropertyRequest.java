package com.propai.backend.dto.request;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class PropertyRequest {

    private String name;
    private String location;
    private String type;
    private BigDecimal price;
    private Integer area;
    private String status;
    private String description;
}