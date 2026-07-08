package com.propai.backend.dto.request;

import lombok.Data;
import java.math.BigDecimal;
import jakarta.validation.constraints.*;

@Data
public class PropertyRequest {

  @NotBlank(message = "Property name is required")
private String name;

@NotBlank(message = "Location is required")
private String location;

@NotBlank(message = "Property type is required")
private String type;

@NotNull(message = "Price is required")
@Positive(message = "Price must be greater than zero")
private BigDecimal price;

@NotNull(message = "Area is required")
@Positive(message = "Area must be greater than zero")
private Integer area;

@NotBlank(message = "Status is required")
private String status;

@NotBlank(message = "Description is required")
private String description;
}