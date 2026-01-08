package com.example.koul_tounsi_springboot.controller;

import com.example.koul_tounsi_springboot.model.Menu;
import com.example.koul_tounsi_springboot.repository.MenuRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    @Autowired
    private MenuRepository repo;

    // GET all menus
    @GetMapping
    public List<Menu> getAll() {
        return repo.findAll();
    }

    // POST new menu
    @PostMapping
    public ResponseEntity<Menu> createMenuItem(@Valid @RequestBody Menu menu) {
        Menu savedMenu = repo.save(menu);
        return ResponseEntity.ok(savedMenu);
    }

    // PUT update menu by id
    @PutMapping("/{id}")
    public ResponseEntity<Menu> updateMenuItem(@PathVariable Long id, @Valid @RequestBody Menu menuDetails) {
        return repo.findById(id)
                .map(menu -> {
                    menu.setName(menuDetails.getName());
                    menu.setPrice(menuDetails.getPrice());
                    menu.setDescription(menuDetails.getDescription());
                    menu.setImageUrl(menuDetails.getImageUrl());
                    Menu updatedMenu = repo.save(menu);
                    return ResponseEntity.ok(updatedMenu);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE menu by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteMenuItem(@PathVariable Long id) {
        return repo.findById(id)
                .map(menu -> {
                    repo.delete(menu);
                    return ResponseEntity.noContent().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
