package com.realestate.demo.controller;

import com.realestate.demo.dto.PropertyResponse;
import com.realestate.demo.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @PostMapping("/{propertyId}")
    public ResponseEntity<String> addFavorite(
            @PathVariable Long propertyId,
            @AuthenticationPrincipal UserDetails userDetails) {
        favoriteService.addFavorite(
                propertyId, userDetails.getUsername());
        return ResponseEntity.ok("Added to favorites");
    }

    @DeleteMapping("/{propertyId}")
    public ResponseEntity<String> removeFavorite(
            @PathVariable Long propertyId,
            @AuthenticationPrincipal UserDetails userDetails) {
        favoriteService.removeFavorite(
                propertyId, userDetails.getUsername());
        return ResponseEntity.ok("Removed from favorites");
    }

    @GetMapping
    public ResponseEntity<List<PropertyResponse>> getMyFavorites(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(
                favoriteService.getUserFavorites(
                        userDetails.getUsername()));
    }
}