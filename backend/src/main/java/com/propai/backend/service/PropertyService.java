package com.propai.backend.service;

import com.propai.backend.dto.request.PropertyRequest;
import com.propai.backend.dto.response.PropertyResponse;

import java.util.List;

public interface PropertyService {

    PropertyResponse createProperty(PropertyRequest request);

    List<PropertyResponse> getAllProperties();

    PropertyResponse getPropertyById(Long id);

    PropertyResponse updateProperty(Long id, PropertyRequest request);

    void deleteProperty(Long id);
}