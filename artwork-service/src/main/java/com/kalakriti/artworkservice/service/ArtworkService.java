package com.kalakriti.artworkservice.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kalakriti.artworkservice.entity.Artwork;
import com.kalakriti.artworkservice.repository.ArtworkRepository;
import com.kalakriti.sharedlibrary.dto.ArtworkDto;
import com.kalakriti.sharedlibrary.exception.ResourceNotFoundException;

@Service
@Transactional(readOnly = true)
public class ArtworkService {

    private final ArtworkRepository repository;

    public ArtworkService(ArtworkRepository repository) {
        this.repository = repository;
    }

    public List<ArtworkDto> getAllArtworks() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    public ArtworkDto getArtwork(Long id) {
        return repository.findById(id).map(this::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Artwork not found with id: " + id));
    }

    public List<ArtworkDto> getByArtist(Long artistId) {
        return repository.findByArtistId(artistId).stream().map(this::toDto).toList();
    }

    public List<ArtworkDto> searchByTitle(String keyword) {
        return repository.findByTitleContainingIgnoreCase(keyword).stream().map(this::toDto).toList();
    }

    @Transactional
    public ArtworkDto createArtwork(Artwork artwork) {
        Artwork saved = repository.save(artwork);
        return toDto(saved);
    }

    @Transactional
    public ArtworkDto updateArtwork(Long id, Artwork updates) {
        Artwork artwork = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artwork not found with id: " + id));
        artwork.setTitle(updates.getTitle());
        artwork.setDescription(updates.getDescription());
        artwork.setPrice(updates.getPrice());
        artwork.setImageUrl(updates.getImageUrl());
        artwork.setArtistId(updates.getArtistId());
        Artwork saved = repository.save(artwork);
        return toDto(saved);
    }

    @Transactional
    public void deleteArtwork(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Artwork not found with id: " + id);
        }
        repository.deleteById(id);
    }

    private ArtworkDto toDto(Artwork artwork) {
        return new ArtworkDto(
                artwork.getId(),
                artwork.getTitle(),
                artwork.getDescription(),
                artwork.getPrice(),
                artwork.getImageUrl(),
                artwork.getArtistId(),
                artwork.getCreatedAt(),
                artwork.getUpdatedAt()
        );
    }
}
