package com.realestate.demo.service;

import com.realestate.demo.dto.PropertyResponse;
import com.realestate.demo.exception.ResourceNotFoundException;
import com.realestate.demo.model.*;
import com.realestate.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final PropertyRepository propertyRepository;
    private final PropertyService propertyService;

    public void addFavorite(Long propertyId, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Property not found"));

        if (favoriteRepository.existsByUserIdAndPropertyId(
                user.getId(), propertyId)) {
            throw new RuntimeException("Already in favorites");
        }

        Favorite favorite = Favorite.builder()
                .user(user)
                .property(property)
                .build();

        favoriteRepository.save(favorite);
    }

    public void removeFavorite(Long propertyId, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Favorite favorite = favoriteRepository
                .findByUserIdAndPropertyId(user.getId(), propertyId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Favorite not found"));

        favoriteRepository.delete(favorite);
    }

    public List<PropertyResponse> getUserFavorites(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        return favoriteRepository.findByUserId(user.getId())
                .stream()
                .map(fav -> propertyService
                        .getPropertyById(fav.getProperty().getId()))
                .collect(Collectors.toList());
    }
}