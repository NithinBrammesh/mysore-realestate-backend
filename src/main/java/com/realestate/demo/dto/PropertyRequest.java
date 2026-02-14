package com.realestate.demo.dto;

import com.realestate.demo.model.PropertyType;
import lombok.Data;
import java.util.List;

@Data
public class PropertyRequest {
    private String title;
    private String description;
    private Double price;
    private String city;
    private String location;
    private PropertyType propertyType;
    private Integer bedrooms;
    private Integer bathrooms;
    private Double areaSqft;
    private List<String> imageUrls;
}