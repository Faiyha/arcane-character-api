package com.faiyha.arcanecharacterapi.service;

import com.faiyha.arcanecharacterapi.entity.ArcaneCharacter;
import com.faiyha.arcanecharacterapi.repository.ArcaneCharacterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArcaneCharacterService {

    private final ArcaneCharacterRepository repository;

    public ArcaneCharacterService(ArcaneCharacterRepository repository) {
        this.repository = repository;
    }

    public List<ArcaneCharacter> getAllCharacters() {
        return repository.findAll();
    }

    public ArcaneCharacter getCharacterById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public ArcaneCharacter addCharacter(ArcaneCharacter character) {
        return repository.save(character);
    }

    public ArcaneCharacter updateCharacter(Long id, ArcaneCharacter updatedCharacter) {
        ArcaneCharacter existingCharacter = repository.findById(id).orElse(null);

        if (existingCharacter == null) {
            return null;
        }

        existingCharacter.setName(updatedCharacter.getName());
        existingCharacter.setDescription(updatedCharacter.getDescription());
        existingCharacter.setRole(updatedCharacter.getRole());
        existingCharacter.setUniverse(updatedCharacter.getUniverse());

        return repository.save(existingCharacter);
    }

    public boolean deleteCharacter(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    public List<ArcaneCharacter> filterByUniverse(String universe) {
        return repository.findByUniverseIgnoreCase(universe);
    }

    public List<ArcaneCharacter> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }
}