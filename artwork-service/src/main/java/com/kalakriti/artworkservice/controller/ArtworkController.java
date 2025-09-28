package com.kalakriti.artworkservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kalakriti.artworkservice.entity.Artwork;
import com.kalakriti.artworkservice.service.ArtworkService;
import com.kalakriti.sharedlibrary.dto.ArtworkDto;
import com.kalakriti.sharedlibrary.dto.ApiResponse;

@RestController
@RequestMapping("/api/artworks")
@Validated
public class ArtworkController {

    private final ArtworkService artworkService;

    public ArtworkController(ArtworkService artworkService) {
        this.artworkService = artworkService;
    }

    @PostMapping
    public ResponseEntity<ArtworkDto> createArtwork(@RequestBody @Validated Artwork artwork) {
        return ResponseEntity.ok(artworkService.createArtwork(artwork));
    }

    @GetMapping
    public ResponseEntity<List<ArtworkDto>> getAllArtworks() {
        return ResponseEntity.ok(artworkService.getAllArtworks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArtworkDto> getArtwork(@PathVariable Long id) {
        return ResponseEntity.ok(artworkService.getArtwork(id));
    }

    @GetMapping("/artist/{artistId}")
    public ResponseEntity<List<ArtworkDto>> getArtworksByArtist(@PathVariable Long artistId) {
        return ResponseEntity.ok(artworkService.getByArtist(artistId));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ArtworkDto>> searchArtworks(@RequestParam("q") String keyword) {
        return ResponseEntity.ok(artworkService.searchByTitle(keyword));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ArtworkDto> updateArtwork(@PathVariable Long id,
                                                    @RequestBody @Validated Artwork artwork) {
        return ResponseEntity.ok(artworkService.updateArtwork(id, artwork));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteArtwork(@PathVariable Long id) {
        artworkService.deleteArtwork(id);
        return ResponseEntity.ok(ApiResponse.success("Artwork deleted successfully"));
    }
}
