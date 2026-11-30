package com.faiyha.arcanecharacterapi.controller;

import com.faiyha.arcanecharacterapi.entity.ArcaneCharacter;
import com.faiyha.arcanecharacterapi.service.ArcaneCharacterService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/characters")
public class ArcaneCharacterController {

    private final ArcaneCharacterService service;

    public ArcaneCharacterController(ArcaneCharacterService service) {
        this.service = service;
    }

    // GET all characters
    // Also supports optional filtering/search:
    // /api/characters?universe=Arcane
    // /api/characters?name=jin
    @GetMapping
    public ResponseEntity<List<ArcaneCharacter>> getCharacters(
            @RequestParam(required = false) String universe,
            @RequestParam(required = false) String name) {

        if (name != null && !name.isBlank()) {
            return ResponseEntity.ok(service.searchByName(name));
        }

        if (universe != null && !universe.isBlank()) {
            return ResponseEntity.ok(service.filterByUniverse(universe));
        }

        return ResponseEntity.ok(service.getAllCharacters());
    }

    // GET one character by ID
    @GetMapping("/{id}")
    public ResponseEntity<ArcaneCharacter> getCharacterById(@PathVariable Long id) {
        ArcaneCharacter character = service.getCharacterById(id);

        if (character == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(character);
    }

    // POST a new character
    @PostMapping
    public ResponseEntity<ArcaneCharacter> addCharacter(
            @Valid @RequestBody ArcaneCharacter character) {

        ArcaneCharacter savedCharacter = service.addCharacter(character);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedCharacter);
    }

    // PUT update an existing character
    @PutMapping("/{id}")
    public ResponseEntity<ArcaneCharacter> updateCharacter(
            @PathVariable Long id,
            @Valid @RequestBody ArcaneCharacter character) {

        ArcaneCharacter updatedCharacter = service.updateCharacter(id, character);

        if (updatedCharacter == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedCharacter);
    }

    // DELETE a character
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCharacter(@PathVariable Long id) {

        boolean deleted = service.deleteCharacter(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}