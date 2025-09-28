package com.kalakriti.artworkservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kalakriti.artworkservice.entity.Artwork;

public interface ArtworkRepository extends JpaRepository<Artwork, Long> {

    List<Artwork> findByArtistId(Long artistId);

    List<Artwork> findByTitleContainingIgnoreCase(String title);
}
