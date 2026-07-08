package com.propai.backend.service.impl;

import com.propai.backend.dto.request.PropertyRequest;
import com.propai.backend.dto.response.PropertyResponse;
import com.propai.backend.entity.Property;
import com.propai.backend.entity.enums.PropertyStatus;
import com.propai.backend.entity.enums.PropertyType;
import com.propai.backend.repository.PropertyRepository;
import com.propai.backend.service.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository repository;

    @Override
    public PropertyResponse createProperty(PropertyRequest request) {

        Property property = Property.builder()
                .name(request.getName())
                .location(request.getLocation())
                .type(parsePropertyType(request.getType()))
                .price(request.getPrice())
                .area(request.getArea())
                .status(parsePropertyStatus(request.getStatus()))
                .description(request.getDescription())
                .build();

        Property saved = repository.save(property);

        return PropertyResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .location(saved.getLocation())
                .type(saved.getType() != null ? saved.getType().name() : null)
                .price(saved.getPrice())
                .area(saved.getArea())
                .status(saved.getStatus() != null ? saved.getStatus().name() : null)
                .description(saved.getDescription())
                .build();
    }

    @Override
    public List<PropertyResponse> getAllProperties() {
        return repository.findAll().stream().map(property ->
                PropertyResponse.builder()
                        .id(property.getId())
                        .name(property.getName())
                        .location(property.getLocation())
                        .type(property.getType() != null ? property.getType().name() : null)
                        .price(property.getPrice())
                        .area(property.getArea())
                        .status(property.getStatus() != null ? property.getStatus().name() : null)
                        .description(property.getDescription())
                        .build()
        ).toList();
    }

    @Override
    public PropertyResponse getPropertyById(Long id) {

        Property property = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        return PropertyResponse.builder()
                .id(property.getId())
                .name(property.getName())
                .location(property.getLocation())
                .type(property.getType() != null ? property.getType().name() : null)
                .price(property.getPrice())
                .area(property.getArea())
                .status(property.getStatus() != null ? property.getStatus().name() : null)
                .description(property.getDescription())
                .build();
    }

    @Override
        public PropertyResponse updateProperty(Long id,
                                        PropertyRequest request) {

        Property property = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Property not found"));

        property.setName(request.getName());
        property.setLocation(request.getLocation());
        property.setType(parsePropertyType(request.getType()));
        property.setPrice(request.getPrice());
        property.setArea(request.getArea());
        property.setStatus(parsePropertyStatus(request.getStatus()));
        property.setDescription(request.getDescription());

        Property updated = repository.save(property);

        return PropertyResponse.builder()
                .id(updated.getId())
                .name(updated.getName())
                .location(updated.getLocation())
                .type(updated.getType() != null ? updated.getType().name() : null)
                .price(updated.getPrice())
                .area(updated.getArea())
                .status(updated.getStatus() != null ? updated.getStatus().name() : null)
                .description(updated.getDescription())
                .build();
        }

        @Override
        public void deleteProperty(Long id) {

        Property property = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Property not found"));

        repository.delete(property);

        }

    private PropertyType parsePropertyType(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Property type is required");
        }
        return PropertyType.valueOf(value.trim().toUpperCase(Locale.ROOT));
    }

    private PropertyStatus parsePropertyStatus(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Property status is required");
        }
        return PropertyStatus.valueOf(value.trim().toUpperCase(Locale.ROOT));
    }
}