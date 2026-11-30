package com.faiyha.arcanecharacterapi.repository;

import com.faiyha.arcanecharacterapi.entity.ArcaneCharacter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArcaneCharacterRepository extends JpaRepository<ArcaneCharacter, Long> {

    List<ArcaneCharacter> findByUniverseIgnoreCase(String universe);

    List<ArcaneCharacter> findByNameContainingIgnoreCase(String name);
}