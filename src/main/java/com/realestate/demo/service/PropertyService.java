package com.realestate.demo.service;

import com.realestate.demo.dto.PropertyRequest;
import com.realestate.demo.dto.PropertyResponse;
import com.realestate.demo.exception.ResourceNotFoundException;
import com.realestate.demo.exception.UnauthorizedException;
import com.realestate.demo.model.*;
import com.realestate.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;
    private final PropertyImageRepository propertyImageRepository;

    public PropertyResponse createProperty(PropertyRequest request,
                                           String agentEmail) {
        User agent = userRepository.findByEmail(agentEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Agent not found"));

        if (agent.getRole() != Role.AGENT &&
                agent.getRole() != Role.ADMIN) {
            throw new UnauthorizedException(
                    "Only agents can create listings");
        }

        Property property = Property.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .price(request.getPrice())
                .city(request.getCity())
                .location(request.getLocation())
                .propertyType(request.getPropertyType())
                .bedrooms(request.getBedrooms())
                .bathrooms(request.getBathrooms())
                .areaSqft(request.getAreaSqft())
                .agent(agent)
                .build();

        Property saved = propertyRepository.save(property);

        if (request.getImageUrls() != null) {
            List<PropertyImage> images = request.getImageUrls().stream()
                    .map(url -> PropertyImage.builder()
                            .imageUrl(url)
                            .property(saved)
                            .build())
                    .collect(Collectors.toList());
            propertyImageRepository.saveAll(images);
            saved.setImages(images);
        }

        return mapToResponse(saved);
    }

    public Page<PropertyResponse> searchProperties(
            String city, Double minPrice, Double maxPrice,
            PropertyType propertyType, int page,
            int size, String sortBy) {

        Pageable pageable = PageRequest.of(page, size,
                Sort.by(Sort.Direction.DESC,
                        sortBy.equals("latest") ? "createdAt" : "price"));

        return propertyRepository
                .searchProperties(city, minPrice, maxPrice,
                        propertyType, pageable)
                .map(this::mapToResponse);
    }

    public PropertyResponse getPropertyById(Long id) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Property not found"));
        return mapToResponse(property);
    }

    public PropertyResponse updateProperty(Long id,
                                           PropertyRequest request,
                                           String agentEmail) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Property not found"));

        if (!property.getAgent().getEmail().equals(agentEmail)) {
            throw new UnauthorizedException(
                    "You can only update your own listings");
        }

        property.setTitle(request.getTitle());
        property.setDescription(request.getDescription());
        property.setPrice(request.getPrice());
        property.setCity(request.getCity());
        property.setLocation(request.getLocation());
        property.setPropertyType(request.getPropertyType());
        property.setBedrooms(request.getBedrooms());
        property.setBathrooms(request.getBathrooms());
        property.setAreaSqft(request.getAreaSqft());

        return mapToResponse(propertyRepository.save(property));
    }

    public void deleteProperty(Long id, String agentEmail) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Property not found"));

        if (!property.getAgent().getEmail().equals(agentEmail)) {
            throw new UnauthorizedException(
                    "You can only delete your own listings");
        }

        propertyRepository.delete(property);
    }

    public PropertyResponse mapToResponse(Property property) {
        PropertyResponse response = new PropertyResponse();
        response.setId(property.getId());
        response.setTitle(property.getTitle());
        response.setDescription(property.getDescription());
        response.setPrice(property.getPrice());
        response.setCity(property.getCity());
        response.setLocation(property.getLocation());
        response.setPropertyType(property.getPropertyType());
        response.setBedrooms(property.getBedrooms());
        response.setBathrooms(property.getBathrooms());
        response.setAreaSqft(property.getAreaSqft());
        response.setAgentName(property.getAgent().getName());
        response.setAgentEmail(property.getAgent().getEmail());
        response.setCreatedAt(property.getCreatedAt());

        if (property.getImages() != null) {
            response.setImageUrls(
                    property.getImages().stream()
                            .map(PropertyImage::getImageUrl)
                            .collect(Collectors.toList()));
        }

        return response;
    }
}