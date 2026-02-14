package com.realestate.demo.dto;

import com.realestate.demo.model.PropertyType;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PropertyResponse {
    private Long id;
    private String title;
    private String description;
    private Double price;
    private String city;
    private String location;
    private PropertyType propertyType;
    private Integer bedrooms;
    private Integer bathrooms;
    private Double areaSqft;
    private String agentName;
    private String agentEmail;
    private List<String> imageUrls;
    private LocalDateTime createdAt;
}