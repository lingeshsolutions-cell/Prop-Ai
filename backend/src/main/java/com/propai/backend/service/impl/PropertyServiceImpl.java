package com.propai.backend.service.impl;

import com.propai.backend.dto.request.PropertyRequest;
import com.propai.backend.dto.response.PropertyResponse;
import com.propai.backend.entity.Property;
import com.propai.backend.repository.PropertyRepository;
import com.propai.backend.service.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository repository;

    @Override
    public PropertyResponse createProperty(PropertyRequest request) {

        Property property = Property.builder()
                .name(request.getName())
                .location(request.getLocation())
                .type(request.getType())
                .price(request.getPrice())
                .area(request.getArea())
                .status(request.getStatus())
                .description(request.getDescription())
                .build();

        Property saved = repository.save(property);

        return PropertyResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .location(saved.getLocation())
                .type(saved.getType())
                .price(saved.getPrice())
                .area(saved.getArea())
                .status(saved.getStatus())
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
                        .type(property.getType())
                        .price(property.getPrice())
                        .area(property.getArea())
                        .status(property.getStatus())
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
                .type(property.getType())
                .price(property.getPrice())
                .area(property.getArea())
                .status(property.getStatus())
                .description(property.getDescription())
                .build();
    }
}