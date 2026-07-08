package com.propai.backend.controller;

import com.propai.backend.dto.request.PropertyRequest;
import com.propai.backend.dto.response.PropertyResponse;
import com.propai.backend.service.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/properties")
@RequiredArgsConstructor
public class PropertyController {

    private final PropertyService propertyService;

    @PostMapping
    public PropertyResponse create(@RequestBody PropertyRequest request) {
        return propertyService.createProperty(request);
    }

    @GetMapping
    public List<PropertyResponse> getAll() {
        return propertyService.getAllProperties();
    }

    @GetMapping("/{id}")
    public PropertyResponse getById(@PathVariable Long id) {
        return propertyService.getPropertyById(id);
    }

    @PutMapping("/{id}")
    public PropertyResponse updateProperty(
            @PathVariable Long id,
            @Valid @RequestBody PropertyRequest request) {

        return propertyService.updateProperty(id, request);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(
            @PathVariable Long id) {

        propertyService.deleteProperty(id);

        return ResponseEntity.noContent().build();

    }
}